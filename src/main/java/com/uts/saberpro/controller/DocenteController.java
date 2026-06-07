package com.uts.saberpro.controller;

import com.uts.saberpro.entity.*;
import com.uts.saberpro.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/docente")
public class DocenteController {

    private final DocenteRepository    docenteRepo;
    private final EstudianteRepository estudianteRepo;
    private final ResultadoRepository  resultadoRepo;
    private final FacultadRepository   facultadRepo;
    private final UsuarioRepository    usuarioRepo;

    public DocenteController(DocenteRepository d, EstudianteRepository e,
                              ResultadoRepository r, FacultadRepository f, UsuarioRepository u) {
        this.docenteRepo = d; this.estudianteRepo = e;
        this.resultadoRepo = r; this.facultadRepo = f; this.usuarioRepo = u;
    }

    private Docente getDocenteActual(Authentication auth) {
        return usuarioRepo.findByUsername(auth.getName())
            .flatMap(u -> u.getReferenciaId() != null
                ? docenteRepo.findById(u.getReferenciaId())
                : java.util.Optional.empty())
            .orElse(null);
    }

    private void addBase(Model model, Authentication auth) {
        usuarioRepo.findByUsername(auth.getName())
            .ifPresent(u -> model.addAttribute("usuario", u));
    }

    /** Convierte puntajeTotal (String) a int de forma segura */
    private int parsePuntaje(String puntajeTotal) {
        if (puntajeTotal == null || puntajeTotal.isBlank()) return 0;
        try { return Integer.parseInt(puntajeTotal.trim()); }
        catch (NumberFormatException e) { return 0; }
    }

    // ── Dashboard ─────────────────────────────────────────────
    @GetMapping("/dashboard")
    @Transactional
    public String dashboard(Model model, Authentication auth) {
        addBase(model, auth);
        Docente docente = getDocenteActual(auth);
        model.addAttribute("docente", docente);
        Long fid = (docente != null && docente.getFacultad() != null)
            ? docente.getFacultad().getId() : null;
        long totalEst = fid != null
            ? estudianteRepo.findByFacultadId(fid).size()
            : estudianteRepo.count();
        long totalRes = fid != null
            ? resultadoRepo.findByEstudianteFacultadId(fid).size()
            : resultadoRepo.count();
        model.addAttribute("totalEstudiantes", totalEst);
        model.addAttribute("totalResultados",  totalRes);
        return "docente/dashboard";
    }

    // ── Consultas ─────────────────────────────────────────────
    @GetMapping("/consultas")
    @Transactional
    public String consultas(@RequestParam(name = "facultadId", required = false) Long fid,
                             @RequestParam(name = "cedula",    required = false) String cedula,
                             Model model, Authentication auth) {
        addBase(model, auth);
        model.addAttribute("facultades", facultadRepo.findAll());
        model.addAttribute("facultadId", fid);
        model.addAttribute("cedula", cedula);
        if (fid != null)
            model.addAttribute("resultados", resultadoRepo.findByEstudianteFacultadId(fid));
        if (cedula != null && !cedula.isBlank())
            resultadoRepo.findByEstudianteNumeroDocumento(cedula.trim())
                .stream().findFirst()
                .ifPresent(r -> model.addAttribute("resultadoUnico", r));
        return "docente/consultas";
    }

    // ── Informe general ───────────────────────────────────────
    @GetMapping("/informes")
    @Transactional
    public String informes(Model model, Authentication auth) {
        addBase(model, auth);
        Docente docente = getDocenteActual(auth);
        model.addAttribute("docente", docente);
        Long fid = (docente != null && docente.getFacultad() != null)
            ? docente.getFacultad().getId() : null;
        List<ResultadoSaberPro> resultados = fid != null
            ? resultadoRepo.findByEstudianteFacultadId(fid)
            : resultadoRepo.findAll();
        model.addAttribute("resultados", resultados);
        return "docente/informes";
    }

    // ── Informe beneficios ────────────────────────────────────
    @GetMapping("/beneficios")
    @Transactional
    public String beneficios(Model model, Authentication auth) {
        addBase(model, auth);
        Docente docente = getDocenteActual(auth);
        model.addAttribute("docente", docente);
        Long fid = (docente != null && docente.getFacultad() != null)
            ? docente.getFacultad().getId() : null;

        List<ResultadoSaberPro> todos = fid != null
            ? resultadoRepo.findByEstudianteFacultadId(fid)
            : resultadoRepo.findAll();

        // Filtrar >= 160 y calcular puntaje como Integer en Java (no en Thymeleaf)
        List<ResultadoBeneficioDTO> conBeneficio = todos.stream()
            .filter(r -> parsePuntaje(r.getPuntajeTotal()) >= 160)
            .map(r -> {
                int p = parsePuntaje(r.getPuntajeTotal());
                String beneficio;
                String nivelLabel;
                String nivelCss;
                if (p >= 241) {
                    beneficio  = "Exoneración nota 5.0 + Beca 100%";
                    nivelLabel = "Nivel 4 ★"; nivelCss = "nivel-4";
                } else if (p >= 200) {
                    beneficio  = "Exoneración del Trabajo de Grado (nota 5.0)";
                    nivelLabel = "Nivel 4";   nivelCss = "nivel-4";
                } else {
                    beneficio  = "Exoneración del Trabajo de Grado (nota 4.5)";
                    nivelLabel = "Nivel 3";   nivelCss = "nivel-3";
                }
                return new ResultadoBeneficioDTO(r, p, nivelLabel, nivelCss, beneficio);
            })
            .collect(Collectors.toList());

        model.addAttribute("resultados", conBeneficio);
        return "docente/informe-beneficios";
    }

    // ── Resolución de beneficios ──────────────────────────────
    @GetMapping("/resolucion")
    @Transactional
    public String resolucion(Model model, Authentication auth) {
        addBase(model, auth);
        Docente docente = getDocenteActual(auth);
        model.addAttribute("docente", docente);
        Long fid = (docente != null && docente.getFacultad() != null)
            ? docente.getFacultad().getId() : null;

        List<ResultadoSaberPro> todos = fid != null
            ? resultadoRepo.findByEstudianteFacultadId(fid)
            : resultadoRepo.findAll();

        List<ResultadoBeneficioDTO> conBeneficio = todos.stream()
            .filter(r -> parsePuntaje(r.getPuntajeTotal()) >= 160)
            .map(r -> {
                int p = parsePuntaje(r.getPuntajeTotal());
                String beneficio;
                String nivelLabel;
                String nivelCss;
                if (p >= 241) {
                    beneficio  = "Exoneración nota 5.0 + Beca 100% derechos de grado";
                    nivelLabel = "Nivel 4 ★"; nivelCss = "nivel-4";
                } else if (p >= 200) {
                    beneficio  = "Exoneración del Trabajo de Grado (nota 5.0)";
                    nivelLabel = "Nivel 4";   nivelCss = "nivel-4";
                } else {
                    beneficio  = "Exoneración del Trabajo de Grado (nota 4.5)";
                    nivelLabel = "Nivel 3";   nivelCss = "nivel-3";
                }
                return new ResultadoBeneficioDTO(r, p, nivelLabel, nivelCss, beneficio);
            })
            .collect(Collectors.toList());

        model.addAttribute("resultados", conBeneficio);
        return "docente/resolucion-beneficios";
    }

    // ── DTO interno ───────────────────────────────────────────
    /** Wrapper que expone puntaje como int y beneficio calculado en Java */
    public static class ResultadoBeneficioDTO {
        private final ResultadoSaberPro resultado;
        private final int    puntaje;
        private final String nivelLabel;
        private final String nivelCss;
        private final String beneficio;

        public ResultadoBeneficioDTO(ResultadoSaberPro r, int p,
                                      String nivelLabel, String nivelCss, String beneficio) {
            this.resultado  = r;
            this.puntaje    = p;
            this.nivelLabel = nivelLabel;
            this.nivelCss   = nivelCss;
            this.beneficio  = beneficio;
        }

        public ResultadoSaberPro getResultado()  { return resultado; }
        public int               getPuntaje()    { return puntaje; }
        public String            getNivelLabel() { return nivelLabel; }
        public String            getNivelCss()   { return nivelCss; }
        public String            getBeneficio()  { return beneficio; }
    }
}
