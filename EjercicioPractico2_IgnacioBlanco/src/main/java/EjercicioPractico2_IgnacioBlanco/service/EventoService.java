/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico2_IgnacioBlanco.service;

import EjercicioPractico2_IgnacioBlanco.domain.Evento;
import EjercicioPractico2_IgnacioBlanco.repository.EventoRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EventoService {

    @Autowired
    private EventoRepository eventoRepository;

    public List<Evento> getEventos() {
        return eventoRepository.findAll();
    }

    public Evento getEvento(Evento evento) {
        return eventoRepository.findById(evento.getId()).orElse(null);
    }

    public List<Evento> getEventosPorEstado(boolean ac2vo) {
        return eventoRepository.findByAc2vo(ac2vo);
    }

    public List<Evento> getEventosPorFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        return eventoRepository.findByFechaBetweenOrderByFechaAsc(fechaInicio, fechaFin);
    }

    public List<Evento> getEventosPorNombre(String nombre) {
        return eventoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public long contarEventosAc2vos(boolean ac2vo) {
        return eventoRepository.countByAc2vo(ac2vo);
    }

    public void save(Evento evento) {
        eventoRepository.save(evento);
    }

    public void delete(Evento evento) {
        eventoRepository.delete(evento);
    }
}