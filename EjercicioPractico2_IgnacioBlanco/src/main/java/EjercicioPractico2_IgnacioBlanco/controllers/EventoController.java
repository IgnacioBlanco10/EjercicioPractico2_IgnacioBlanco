/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico2_IgnacioBlanco.controllers;

import EjercicioPractico2_IgnacioBlanco.domain.Evento;
import EjercicioPractico2_IgnacioBlanco.service.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EventoController {

    @Autowired
    private EventoService eventoService;

    @GetMapping("/eventos")
    public String listadoEventos(Model model) {
        var listaEventos = eventoService.getEventos();
        model.addAttribute("eventos", listaEventos);
        return "evento/listaEventos";
    }

    @GetMapping("/eventos/nuevo")
    public String nuevoEvento(Evento evento) {
        return "evento/formEvento";
    }

    @PostMapping("/eventos/guardar")
    public String guardarEvento(Evento evento) {
        eventoService.save(evento);
        return "redirect:/eventos";
    }

    @GetMapping("/eventos/modificar/{id}")
    public String modificarEvento(@PathVariable("id") Long id, Model model) {
        Evento evento = new Evento();
        evento.setId(id);
        evento = eventoService.getEvento(evento);

        model.addAttribute("evento", evento);
        return "evento/formEvento";
    }

    @GetMapping("/eventos/eliminar/{id}")
    public String eliminarEvento(@PathVariable("id") Long id) {
        Evento evento = new Evento();
        evento.setId(id);
        eventoService.delete(evento);
        return "redirect:/eventos";
    }
}