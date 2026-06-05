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

    @GetMapping("/dashboard")
    @Transactional
    public String dashboard(Model model, Authentication auth) {
        addBase(model, auth);
        Docente docente = getDocenteActual(auth);
        model.addAttribute("docente", docente);
        Long fid = (docente != null && docente.getFacultad() != null) ? docente.getFacultad().getId() : null;
        long totalEst = fid != null ? estudianteRepo.findByFacultadId(fid).size() : estudianteRepo.count();
        long totalRes = fid != null ? resultadoRepo.findByEstudianteFacultadId(fid).size() : resultadoRepo.count();
        model.addAttribute("totalEstudiantes", totalEst);
        model.addAttribute("totalResultados",  totalRes);
        return "docente/dashboard";
    }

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

    @GetMapping("/informes")
    @Transactional
    public String informes(Model model, Authentication auth) {
        addBase(model, auth);
        Docente docente = getDocenteActual(auth);
        model.addAttribute("docente", docente);
        Long fid = (docente != null && docente.getFacultad() != null) ? docente.getFacultad().getId() : null;
        List<ResultadoSaberPro> resultados = fid != null
            ? resultadoRepo.findByEstudianteFacultadId(fid)
            : resultadoRepo.findAll();
        model.addAttribute("resultados", resultados);
        return "docente/informes";
    }

    // ── FIX 1: ahora retorna el template dedicado "docente/informe-beneficios"
    @GetMapping("/beneficios")
    @Transactional
    public String beneficios(Model model, Authentication auth) {
        addBase(model, auth);
        Docente docente = getDocenteActual(auth);
        model.addAttribute("docente", docente);
        Long fid = (docente != null && docente.getFacultad() != null) ? docente.getFacultad().getId() : null;
        List<ResultadoSaberPro> todos = fid != null
            ? resultadoRepo.findByEstudianteFacultadId(fid)
            : resultadoRepo.findAll();
        List<ResultadoSaberPro> conBeneficio = todos.stream()
            .filter(r -> { try { return Integer.parseInt(r.getPuntajeTotal()) >= 160; } catch (Exception e) { return false; } })
            .collect(Collectors.toList());
        model.addAttribute("resultados", conBeneficio);
        return "docente/informe-beneficios"; // FIX: antes devolvía "docente/informes"
    }

    // ── FIX 2: endpoint nuevo para la resolución de beneficios del docente
    @GetMapping("/resolucion")
    @Transactional
    public String resolucion(Model model, Authentication auth) {
        addBase(model, auth);
        Docente docente = getDocenteActual(auth);
        model.addAttribute("docente", docente);
        Long fid = (docente != null && docente.getFacultad() != null) ? docente.getFacultad().getId() : null;
        List<ResultadoSaberPro> todos = fid != null
            ? resultadoRepo.findByEstudianteFacultadId(fid)
            : resultadoRepo.findAll();
        List<ResultadoSaberPro> conBeneficio = todos.stream()
            .filter(r -> { try { return Integer.parseInt(r.getPuntajeTotal()) >= 160; } catch (Exception e) { return false; } })
            .collect(Collectors.toList());
        model.addAttribute("resultados", conBeneficio);
        return "docente/resolucion-beneficios";
    }
}
