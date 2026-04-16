/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico2_IgnacioBlanco.controllers;

import EjercicioPractico2_IgnacioBlanco.service.EventoService;
import EjercicioPractico2_IgnacioBlanco.service.UsuarioService;
import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ConsultaController {

    @Autowired
    private EventoService eventoService;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/consultas")
    public String mostrarConsultas() {
        return "consulta/consultas";
    }

    @GetMapping("/consultas/eventos-estado")
    public String eventosPorEstado(@RequestParam("ac2vo") boolean ac2vo, Model model) {
        var listaEventos = eventoService.getEventosPorEstado(ac2vo);
        model.addAttribute("titulo", "Eventos por estado");
        model.addAttribute("eventos", listaEventos);
        return "consulta/resultadoEventos";
    }

    @GetMapping("/consultas/eventos-fechas")
    public String eventosPorFechas(@RequestParam("fechaInicio") LocalDate fechaInicio,
            @RequestParam("fechaFin") LocalDate fechaFin,
            Model model) {
        var listaEventos = eventoService.getEventosPorFechas(fechaInicio, fechaFin);
        model.addAttribute("titulo", "Eventos por rango de fechas");
        model.addAttribute("eventos", listaEventos);
        return "consulta/resultadoEventos";
    }

    @GetMapping("/consultas/usuarios-rol")
    public String usuariosPorRol(@RequestParam("nombreRol") String nombreRol, Model model) {
        var listaUsuarios = usuarioService.getUsuariosPorRol(nombreRol);
        model.addAttribute("titulo", "Usuarios por rol");
        model.addAttribute("usuarios", listaUsuarios);
        return "consulta/resultadoUsuarios";
    }

    @GetMapping("/consultas/contar-eventos-activos")
    public String contarEventosActivos(Model model) {
        long totalActivos = eventoService.contarEventosAc2vos(true);
        model.addAttribute("titulo", "Cantidad de eventos activos");
        model.addAttribute("totalActivos", totalActivos);
        return "consulta/resultadoConteo";
    }
}
