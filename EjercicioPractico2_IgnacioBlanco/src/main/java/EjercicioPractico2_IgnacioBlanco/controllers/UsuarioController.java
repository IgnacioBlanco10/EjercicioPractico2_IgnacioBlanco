/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico2_IgnacioBlanco.controllers;

import EjercicioPractico2_IgnacioBlanco.domain.Usuario;
import EjercicioPractico2_IgnacioBlanco.service.RolService;
import EjercicioPractico2_IgnacioBlanco.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private RolService rolService;

    @GetMapping("/usuarios")
    public String listadoUsuarios(Model model) {
        var listaUsuarios = usuarioService.getUsuarios();
        model.addAttribute("usuarios", listaUsuarios);
        return "usuario/listaUsuarios";
    }

    @GetMapping("/usuarios/nuevo")
    public String nuevoUsuario(Usuario usuario, Model model) {
        model.addAttribute("roles", rolService.getRoles());
        return "usuario/formUsuario";
    }

    @PostMapping("/usuarios/guardar")
    public String guardarUsuario(Usuario usuario) {
        usuarioService.save(usuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/usuarios/modificar/{id}")
    public String modificarUsuario(@PathVariable("id") Long id, Model model) {
        Usuario usuario = new Usuario();
        usuario.setId(id);
        usuario = usuarioService.getUsuario(usuario);

        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", rolService.getRoles());
        return "usuario/formUsuario";
    }

    @GetMapping("/usuarios/eliminar/{id}")
    public String eliminarUsuario(@PathVariable("id") Long id) {
        Usuario usuario = new Usuario();
        usuario.setId(id);
        usuarioService.delete(usuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/usuarios/detalle/{id}")
    public String detalleUsuario(@PathVariable("id") Long id, Model model) {
        Usuario usuario = new Usuario();
        usuario.setId(id);
        usuario = usuarioService.getUsuario(usuario);

        model.addAttribute("usuario", usuario);
        return "usuario/detalleUsuario";
    }
}
