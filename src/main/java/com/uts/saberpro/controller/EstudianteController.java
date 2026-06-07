package com.uts.saberpro.controller;

import com.uts.saberpro.entity.*;
import com.uts.saberpro.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;

@Controller
@RequestMapping("/estudiante")
public class EstudianteController {

    private final EstudianteRepository estudianteRepo;
    private final ResultadoRepository  resultadoRepo;
    private final UsuarioRepository    usuarioRepo;

    private static final String UPLOAD_DIR = "uploads/comprobantes/";

    public EstudianteController(EstudianteRepository e, ResultadoRepository r, UsuarioRepository u) {
        this.estudianteRepo = e; this.resultadoRepo = r; this.usuarioRepo = u;
    }

    private Estudiante getEstudianteActual(Authentication auth) {
        return usuarioRepo.findByUsername(auth.getName())
            .flatMap(u -> u.getReferenciaId() != null
                ? estudianteRepo.findById(u.getReferenciaId())
                : estudianteRepo.findByNumeroDocumento(auth.getName()))
            .orElse(null);
    }

    private void addBase(Model model, Authentication auth, Estudiante e) {
        usuarioRepo.findByUsername(auth.getName())
            .ifPresent(u -> model.addAttribute("usuario", u));
        model.addAttribute("estudiante", e);
    }

    /** Calcula y añade los booleanos de beneficio al model a partir del último resultado */
    private void addBeneficios(Model model, ResultadoSaberPro r) {
        int puntaje = 0;
        try { puntaje = Integer.parseInt(r.getPuntajeTotal()); }
        catch (NumberFormatException ignored) {}
        model.addAttribute("ultimoResultado",  r);
        model.addAttribute("tieneBecaCompleta", puntaje >= 241);
        model.addAttribute("tieneExoneracion",  puntaje >= 200);
        model.addAttribute("tieneDescuento",    puntaje >= 160);
        model.addAttribute("puntajeNumerico",   puntaje);
    }

    // ── Dashboard ─────────────────────────────────────────────
    @GetMapping("/dashboard")
    @Transactional
    public String dashboard(Model model, Authentication auth) {
        Estudiante e = getEstudianteActual(auth);
        addBase(model, auth, e);
        if (e != null) {
            resultadoRepo.findFirstByEstudianteIdOrderByFechaRegistroDesc(e.getId())
                .ifPresent(r -> addBeneficios(model, r));
        }
        return "estudiante/dashboard";
    }

    // ── Perfil ────────────────────────────────────────────────
    @GetMapping("/perfil")
    @Transactional
    public String perfil(Model model, Authentication auth) {
        addBase(model, auth, getEstudianteActual(auth));
        return "estudiante/perfil";
    }

    // ── Resultados ────────────────────────────────────────────
    @GetMapping("/resultados")
    @Transactional
    public String resultados(Model model, Authentication auth) {
        Estudiante e = getEstudianteActual(auth);
        addBase(model, auth, e);
        if (e != null) {
            List<ResultadoSaberPro> resultados = resultadoRepo.findByEstudianteId(e.getId());
            model.addAttribute("resultados", resultados);
            if (!resultados.isEmpty())
                model.addAttribute("ultimoResultado", resultados.get(0));
        }
        return "estudiante/resultados";
    }

    // ── Beneficios ────────────────────────────────────────────
    @GetMapping("/beneficios")
    @Transactional
    public String beneficios(Model model, Authentication auth) {
        Estudiante e = getEstudianteActual(auth);
        addBase(model, auth, e);
        if (e != null) {
            resultadoRepo.findFirstByEstudianteIdOrderByFechaRegistroDesc(e.getId())
                .ifPresent(r -> addBeneficios(model, r));
        }
        return "estudiante/beneficios";
    }

    // ── Subir comprobante ─────────────────────────────────────
    @PostMapping("/pago/cargar")
    @Transactional
    public String cargarPago(@RequestParam("archivo") MultipartFile archivo,
                              Authentication auth, RedirectAttributes ra) {
        Estudiante e = getEstudianteActual(auth);
        if (e == null) {
            ra.addFlashAttribute("error", "Estudiante no encontrado.");
            return "redirect:/estudiante/dashboard";
        }
        if (archivo.isEmpty()) {
            ra.addFlashAttribute("error", "Selecciona un archivo.");
            return "redirect:/estudiante/dashboard";
        }
        try {
            Path uploadPath = Paths.get(UPLOAD_DIR);
            if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);
            String filename = e.getNumeroDocumento() + "_" + System.currentTimeMillis()
                              + "_" + archivo.getOriginalFilename();
            archivo.transferTo(uploadPath.resolve(filename).toFile());
            e.setPagoUrl(UPLOAD_DIR + filename);
            estudianteRepo.save(e);
            ra.addFlashAttribute("mensaje", "Comprobante cargado correctamente. La coordinación lo revisará pronto.");
        } catch (IOException ex) {
            ra.addFlashAttribute("error", "Error al subir el archivo: " + ex.getMessage());
        }
        return "redirect:/estudiante/dashboard";
    }
}
