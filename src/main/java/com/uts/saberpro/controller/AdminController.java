package com.uts.saberpro.controller;

import com.uts.saberpro.entity.*;
import com.uts.saberpro.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final FacultadRepository facultadRepo;
    private final DirectorRepository directorRepo;
    private final DocenteRepository  docenteRepo;
    private final UsuarioRepository  usuarioRepo;

    public AdminController(FacultadRepository f, DirectorRepository d,
                           DocenteRepository dc, UsuarioRepository u) {
        this.facultadRepo = f; this.directorRepo = d;
        this.docenteRepo = dc; this.usuarioRepo = u;
    }

    private void addUsuario(Model model, Authentication auth) {
        usuarioRepo.findByUsername(auth.getName())
            .ifPresent(u -> model.addAttribute("usuario", u));
    }

    @GetMapping("/dashboard")
    @Transactional
    public String dashboard(Model model, Authentication auth) {
        addUsuario(model, auth);
        model.addAttribute("totalFacultades", facultadRepo.count());
        model.addAttribute("totalDirectores",  directorRepo.count());
        model.addAttribute("totalDocentes",    docenteRepo.count());
        return "admin/dashboard";
    }

    // ── FACULTADES ────────────────────────────────────────────
    @GetMapping("/facultades")
    @Transactional
    public String facultades(Model model, Authentication auth) {
        addUsuario(model, auth);
        model.addAttribute("facultades", facultadRepo.findAll());
        model.addAttribute("facultad",   new Facultad());
        return "admin/facultades";
    }

    @PostMapping("/facultades/guardar")
    @Transactional
    public String guardarFacultad(@ModelAttribute Facultad f, RedirectAttributes ra) {
        facultadRepo.save(f);
        ra.addFlashAttribute("mensaje", "Facultad guardada.");
        return "redirect:/admin/facultades";
    }

    @GetMapping("/facultades/editar/{id}")
    @Transactional
    public String editarFacultad(@PathVariable Long id, Model model, Authentication auth) {
        addUsuario(model, auth);
        model.addAttribute("facultades", facultadRepo.findAll());
        model.addAttribute("facultad",   facultadRepo.findById(id).orElseThrow());
        return "admin/facultades";
    }

    @GetMapping("/facultades/eliminar/{id}")
    @Transactional
    public String eliminarFacultad(@PathVariable Long id, RedirectAttributes ra) {
        facultadRepo.deleteById(id);
        ra.addFlashAttribute("mensaje", "Facultad eliminada.");
        return "redirect:/admin/facultades";
    }

    // ── DIRECTORES ────────────────────────────────────────────
    @GetMapping("/directores")
    @Transactional
    public String directores(Model model, Authentication auth) {
        addUsuario(model, auth);
        model.addAttribute("directores", directorRepo.findAll());
        model.addAttribute("director",   new Director());
        model.addAttribute("facultades", facultadRepo.findAll());
        return "admin/directores";
    }

    @PostMapping("/directores/guardar")
    @Transactional
    public String guardarDirector(@ModelAttribute Director d,
                                  @RequestParam(name = "facultadId", required = false) Long fid,
                                  RedirectAttributes ra) {
        if (fid != null) facultadRepo.findById(fid).ifPresent(d::setFacultad);
        directorRepo.save(d);
        ra.addFlashAttribute("mensaje", "Director guardado.");
        return "redirect:/admin/directores";
    }

    @GetMapping("/directores/editar/{id}")
    @Transactional
    public String editarDirector(@PathVariable Long id, Model model, Authentication auth) {
        addUsuario(model, auth);
        model.addAttribute("directores", directorRepo.findAll());
        model.addAttribute("director",   directorRepo.findById(id).orElseThrow());
        model.addAttribute("facultades", facultadRepo.findAll());
        return "admin/directores";
    }

    @GetMapping("/directores/eliminar/{id}")
    @Transactional
    public String eliminarDirector(@PathVariable Long id, RedirectAttributes ra) {
        directorRepo.deleteById(id);
        ra.addFlashAttribute("mensaje", "Director eliminado.");
        return "redirect:/admin/directores";
    }

    // ── DOCENTES ──────────────────────────────────────────────
    @GetMapping("/docentes")
    @Transactional
    public String docentes(Model model, Authentication auth) {
        addUsuario(model, auth);
        model.addAttribute("docentes",   docenteRepo.findAll());
        model.addAttribute("docente",    new Docente());
        model.addAttribute("facultades", facultadRepo.findAll());
        return "admin/docentes";
    }

    @PostMapping("/docentes/guardar")
    @Transactional
    public String guardarDocente(@ModelAttribute Docente d,
                                 @RequestParam(name = "facultadId", required = false) Long fid,
                                 RedirectAttributes ra) {
        if (fid != null) facultadRepo.findById(fid).ifPresent(d::setFacultad);
        docenteRepo.save(d);
        ra.addFlashAttribute("mensaje", "Docente guardado.");
        return "redirect:/admin/docentes";
    }

    @GetMapping("/docentes/editar/{id}")
    @Transactional
    public String editarDocente(@PathVariable Long id, Model model, Authentication auth) {
        addUsuario(model, auth);
        model.addAttribute("docentes",   docenteRepo.findAll());
        model.addAttribute("docente",    docenteRepo.findById(id).orElseThrow());
        model.addAttribute("facultades", facultadRepo.findAll());
        return "admin/docentes";
    }

    @GetMapping("/docentes/eliminar/{id}")
    @Transactional
    public String eliminarDocente(@PathVariable Long id, RedirectAttributes ra) {
        docenteRepo.deleteById(id);
        ra.addFlashAttribute("mensaje", "Docente eliminado.");
        return "redirect:/admin/docentes";
    }
}
