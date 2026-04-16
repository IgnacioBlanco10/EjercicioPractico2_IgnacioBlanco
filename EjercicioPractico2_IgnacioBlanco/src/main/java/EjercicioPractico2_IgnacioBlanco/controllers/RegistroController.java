/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico2_IgnacioBlanco.controllers;

import EjercicioPractico2_IgnacioBlanco.domain.Rol;
import EjercicioPractico2_IgnacioBlanco.domain.Usuario;
import EjercicioPractico2_IgnacioBlanco.service.CorreoService;
import EjercicioPractico2_IgnacioBlanco.service.RolService;
import EjercicioPractico2_IgnacioBlanco.service.UsuarioService;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegistroController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private RolService rolService;

    @Autowired
    private CorreoService correoService;

    @GetMapping("/registro")
    public String mostrarRegistro(Usuario usuario) {
        return "registro";
    }

    @PostMapping("/registro/guardar")
    public String guardarRegistro(Usuario usuario, Model model) {

        if (usuarioService.existeEmail(usuario.getEmail())) {
            model.addAttribute("errorRegistro", "El correo ya está registrado");
            return "registro";
        }

        Rol rolCliente = rolService.getRolPorNombre("CLIENTE");
        usuario.setRol(rolCliente);
        usuario.setAc2vo(true);
        usuario.setFechaCreacion(LocalDateTime.now());

        usuarioService.save(usuario);

        try {
            correoService.enviarCorreoBienvenida(usuario.getEmail(), usuario.getNombre());
        } catch (Exception e) {
            System.out.println("No se pudo enviar el correo: " + e.getMessage());
        }

        return "redirect:/login";
    }
}