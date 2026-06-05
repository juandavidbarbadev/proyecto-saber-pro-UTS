package com.uts.saberpro.controller;

import com.uts.saberpro.entity.Estudiante;
import com.uts.saberpro.entity.Usuario;
import com.uts.saberpro.repository.EstudianteRepository;
import com.uts.saberpro.repository.UsuarioRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class AuthController {

    private final UsuarioRepository  usuarioRepo;
    private final EstudianteRepository estudianteRepo;

    public AuthController(UsuarioRepository usuarioRepo,
                          EstudianteRepository estudianteRepo) {
        this.usuarioRepo    = usuarioRepo;
        this.estudianteRepo = estudianteRepo;
    }

    @GetMapping("/login")
    public String loginPage(
            @RequestParam(value = "error",  required = false) String error,
            @RequestParam(value = "logout", required = false) String logout,
            Model model) {
        if (error  != null) model.addAttribute("error",   "Usuario o contraseña incorrectos.");
        if (logout != null) model.addAttribute("mensaje", "Sesión cerrada correctamente.");
        return "login";
    }

    @GetMapping("/")
    public String root() {
        return "redirect:/login";
    }

    // ── Página pública con todos los usuarios y contraseñas ───
    @GetMapping("/usuarios")
    public String usuariosPage(Model model) {

        List<Usuario> todos = usuarioRepo.findAll();

        List<Usuario> admins       = todos.stream().filter(u -> "ADMIN".equals(u.getRol())).toList();
        List<Usuario> coordinadores= todos.stream().filter(u -> "COORDINADOR".equals(u.getRol())).toList();
        List<Usuario> docentes     = todos.stream().filter(u -> "DOCENTE".equals(u.getRol())).toList();
        List<Usuario> estudiantes  = todos.stream().filter(u -> "ESTUDIANTE".equals(u.getRol())).toList();

        // Mapa referenciaId -> nombreCompleto para mostrar el nombre del estudiante
        Map<Long, String> nombresEstudiantes = new HashMap<>();
        estudianteRepo.findAll().forEach(e ->
            nombresEstudiantes.put(e.getId(), e.getNombreCompleto())
        );

        model.addAttribute("admins",            admins);
        model.addAttribute("coordinadores",     coordinadores);
        model.addAttribute("docentes",          docentes);
        model.addAttribute("estudiantes",       estudiantes);
        model.addAttribute("nombresEstudiantes",nombresEstudiantes);

        return "usuarios";
    }
}
