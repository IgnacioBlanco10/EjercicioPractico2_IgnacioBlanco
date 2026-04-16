/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package EjercicioPractico2_IgnacioBlanco.repository;

import EjercicioPractico2_IgnacioBlanco.domain.Evento;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoRepository extends JpaRepository<Evento, Long> {

    List<Evento> findByAc2vo(boolean ac2vo);

    List<Evento> findByFechaBetweenOrderByFechaAsc(LocalDate fechaInicio, LocalDate fechaFin);

    List<Evento> findByNombreContainingIgnoreCase(String nombre);

    long countByAc2vo(boolean ac2vo);
}