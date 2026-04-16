/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico2_IgnacioBlanco.controllers;

import EjercicioPractico2_IgnacioBlanco.domain.Rol;
import EjercicioPractico2_IgnacioBlanco.service.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RolController {

    @Autowired
    private RolService rolService;

    @GetMapping("/roles")
    public String listadoRoles(Model model) {
        var listaRoles = rolService.getRoles();
        model.addAttribute("roles", listaRoles);
        return "rol/listaRoles";
    }

    @GetMapping("/roles/nuevo")
    public String nuevoRol(Rol rol) {
        return "rol/formRol";
    }

    @PostMapping("/roles/guardar")
    public String guardarRol(Rol rol) {
        rolService.save(rol);
        return "redirect:/roles";
    }

    @GetMapping("/roles/modificar/{id}")
    public String modificarRol(Rol rol, Model model) {
        rol = rolService.getRol(rol);
        model.addAttribute("rol", rol);
        return "rol/formRol";
    }

    @GetMapping("/roles/eliminar/{id}")
    public String eliminarRol(Rol rol) {
        rolService.delete(rol);
        return "redirect:/roles";
    }
}
