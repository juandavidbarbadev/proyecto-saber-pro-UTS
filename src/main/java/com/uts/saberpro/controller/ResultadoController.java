package com.uts.saberpro.controller;

import com.uts.saberpro.entity.*;
import com.uts.saberpro.repository.*;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/coordinador/resultados")
public class ResultadoController {

    private final ResultadoRepository  resultadoRepo;
    private final EstudianteRepository estudianteRepo;
    private final UsuarioRepository    usuarioRepo;

    public ResultadoController(ResultadoRepository r, EstudianteRepository e, UsuarioRepository u) {
        this.resultadoRepo  = r;
        this.estudianteRepo = e;
        this.usuarioRepo    = u;
    }

    private void addUsuario(Model model, Authentication auth) {
        usuarioRepo.findByUsername(auth.getName())
            .ifPresent(u -> model.addAttribute("usuario", u));
    }

    // ── Formulario de carga de resultado ──────────────────────
    @GetMapping("/nuevo")
    @Transactional
    public String formularioNuevo(
            @RequestParam(name = "estudianteId", required = false) Long estudianteId,
            Model model, Authentication auth) {
        addUsuario(model, auth);
        model.addAttribute("estudiantes", estudianteRepo.findAll());
        model.addAttribute("resultado", new ResultadoSaberPro());
        model.addAttribute("estudianteIdSeleccionado", estudianteId);
        return "coordinador/resultado-nuevo";
    }

    // ── Guardar resultado ──────────────────────────────────────
    @PostMapping("/guardar")
    @Transactional
    public String guardarResultado(
            @ModelAttribute ResultadoSaberPro resultado,
            @RequestParam(name = "estudianteId") Long estudianteId,
            RedirectAttributes ra) {

        Estudiante estudiante = estudianteRepo.findById(estudianteId)
            .orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado"));

        resultado.setEstudiante(estudiante);
        resultado.setFechaRegistro(LocalDate.now());

        // Calcular nivel automáticamente según puntaje total
        try {
            int puntaje = Integer.parseInt(resultado.getPuntajeTotal());
            if      (puntaje >= 201) resultado.setNivelSaberPro("4");
            else if (puntaje >= 161) resultado.setNivelSaberPro("3");
            else if (puntaje >= 121) resultado.setNivelSaberPro("2");
            else                     resultado.setNivelSaberPro("1");
        } catch (NumberFormatException ignored) {
            resultado.setNivelSaberPro("1");
        }

        resultadoRepo.save(resultado);
        ra.addFlashAttribute("mensaje",
            "Resultado registrado para: " + estudiante.getNombreCompleto());
        return "redirect:/coordinador/estudiantes";
    }

    // ── Eliminar resultado ──────────────────────────────────────
    @GetMapping("/eliminar/{id}")
    @Transactional
    public String eliminarResultado(@PathVariable Long id, RedirectAttributes ra) {
        resultadoRepo.deleteById(id);
        ra.addFlashAttribute("mensaje", "Resultado eliminado.");
        return "redirect:/coordinador/informes";
    }
}
