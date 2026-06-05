package com.uts.saberpro.controller;

import com.uts.saberpro.entity.*;
import com.uts.saberpro.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/coordinador")
public class CoordinadorController {

    private final EstudianteRepository estudianteRepo;
    private final ResultadoRepository  resultadoRepo;
    private final FacultadRepository   facultadRepo;
    private final UsuarioRepository    usuarioRepo;

    public CoordinadorController(EstudianteRepository estudianteRepo,
                                  ResultadoRepository  resultadoRepo,
                                  FacultadRepository   facultadRepo,
                                  UsuarioRepository    usuarioRepo) {
        this.estudianteRepo = estudianteRepo;
        this.resultadoRepo  = resultadoRepo;
        this.facultadRepo   = facultadRepo;
        this.usuarioRepo    = usuarioRepo;
    }

    private void addUsuario(Model model, Authentication auth) {
        usuarioRepo.findByUsername(auth.getName())
            .ifPresent(u -> model.addAttribute("usuario", u));
    }

    // ── Dashboard ─────────────────────────────────────────────
    @GetMapping("/dashboard")
    @Transactional
    public String dashboard(Model model, Authentication auth) {
        addUsuario(model, auth);
        long total    = estudianteRepo.count();
        long conRes   = resultadoRepo.count();
        long sinRes   = total - conRes;
        model.addAttribute("totalEstudiantes", total);
        model.addAttribute("aprobados",        estudianteRepo.countByAprobadoSaberProTrue());
        model.addAttribute("totalResultados",  conRes);
        model.addAttribute("sinResultados",    Math.max(sinRes, 0));
        return "coordinador/dashboard";
    }

    // ══════════════════════════════════════════════════════════
    //  GESTIÓN DE ESTUDIANTES
    // ══════════════════════════════════════════════════════════
    @GetMapping("/estudiantes")
    @Transactional
    public String estudiantes(Model model, Authentication auth) {
        addUsuario(model, auth);
        model.addAttribute("estudiantes", estudianteRepo.findAll());
        model.addAttribute("estudiante",  new Estudiante());
        model.addAttribute("facultades",  facultadRepo.findAll());
        return "coordinador/estudiantes";
    }

    @PostMapping("/estudiantes/guardar")
    @Transactional
    public String guardarEstudiante(@ModelAttribute Estudiante estudiante,
                                    @RequestParam(name = "facultadId", required = false) Long facultadId,
                                    RedirectAttributes ra) {
        if (facultadId != null)
            facultadRepo.findById(facultadId).ifPresent(estudiante::setFacultad);
        estudianteRepo.save(estudiante);
        ra.addFlashAttribute("mensaje", "Estudiante guardado correctamente.");
        return "redirect:/coordinador/estudiantes";
    }

    @GetMapping("/estudiantes/editar/{id}")
    @Transactional
    public String editarEstudiante(@PathVariable Long id, Model model, Authentication auth) {
        addUsuario(model, auth);
        model.addAttribute("estudiantes", estudianteRepo.findAll());
        model.addAttribute("estudiante",  estudianteRepo.findById(id).orElseThrow());
        model.addAttribute("facultades",  facultadRepo.findAll());
        return "coordinador/estudiantes";
    }

    @GetMapping("/estudiantes/eliminar/{id}")
    @Transactional
    public String eliminarEstudiante(@PathVariable Long id, RedirectAttributes ra) {
        estudianteRepo.deleteById(id);
        ra.addFlashAttribute("mensaje", "Estudiante eliminado.");
        return "redirect:/coordinador/estudiantes";
    }

    @GetMapping("/estudiantes/{id}/aprobar")
    @Transactional
    public String aprobarEstudiante(@PathVariable Long id, RedirectAttributes ra) {
        estudianteRepo.findById(id).ifPresent(e -> {
            e.setAprobadoSaberPro(true);
            estudianteRepo.save(e);
        });
        ra.addFlashAttribute("mensaje", "Estudiante aprobado para Saber Pro.");
        return "redirect:/coordinador/estudiantes";
    }

    @GetMapping("/estudiantes/{id}/rechazar")
    @Transactional
    public String rechazarEstudiante(@PathVariable Long id, RedirectAttributes ra) {
        estudianteRepo.findById(id).ifPresent(e -> {
            e.setAprobadoSaberPro(false);
            estudianteRepo.save(e);
        });
        ra.addFlashAttribute("mensaje", "Aprobación revocada.");
        return "redirect:/coordinador/estudiantes";
    }

    // ══════════════════════════════════════════════════════════
    //  INFORME GENERAL
    // ══════════════════════════════════════════════════════════
    @GetMapping("/informes")
    @Transactional
    public String informeGeneral(Model model, Authentication auth) {
        addUsuario(model, auth);
        List<ResultadoSaberPro> resultados = resultadoRepo.findAll();
        model.addAttribute("resultados",       resultados);
        model.addAttribute("totalEstudiantes", estudianteRepo.count());
        model.addAttribute("aprobados",        estudianteRepo.countByAprobadoSaberProTrue());
        return "coordinador/informes";
    }

    // ── Informe Detallado por Programa ────────────────────────
    @GetMapping("/informes/detallado")
    @Transactional
    public String informeDetallado(
            @RequestParam(name = "facultadId", required = false) Long facultadId,
            Model model, Authentication auth) {
        addUsuario(model, auth);
        model.addAttribute("facultades", facultadRepo.findAll());
        model.addAttribute("facultadSeleccionada", facultadId);

        List<ResultadoSaberPro> resultados = facultadId != null
            ? resultadoRepo.findByEstudianteFacultadId(facultadId)
            : resultadoRepo.findAll();
        model.addAttribute("resultados", resultados);
        return "coordinador/informe-detallado";
    }

    // ── Informe por Cédula (único) ────────────────────────────
    @GetMapping("/informes/unico")
    @Transactional
    public String informeUnico(
            @RequestParam(name = "cedula", required = false) String cedula,
            Model model, Authentication auth) {
        addUsuario(model, auth);
        model.addAttribute("filtroCedula", cedula);
        if (cedula != null && !cedula.isBlank()) {
            resultadoRepo.findByEstudianteNumeroDocumento(cedula.trim())
                .stream().findFirst()
                .ifPresent(r -> model.addAttribute("resultadoUnico", r));
        }
        return "coordinador/informe-unico";
    }

    // ── Informe de Beneficios ─────────────────────────────────
    @GetMapping("/informes/beneficios")
    @Transactional
    public String informeBeneficios(Model model, Authentication auth) {
        addUsuario(model, auth);
        // Solo estudiantes con puntaje >= 160 (nivel 3 o 4) tienen beneficios
        List<ResultadoSaberPro> todos = resultadoRepo.findAll();
        List<ResultadoSaberPro> conBeneficio = todos.stream()
            .filter(r -> {
                try {
                    int p = Integer.parseInt(r.getPuntajeTotal());
                    return p >= 160;
                } catch (Exception e) { return false; }
            })
            .collect(Collectors.toList());
        model.addAttribute("resultados", conBeneficio);
        return "coordinador/informe-beneficios";
    }
}
