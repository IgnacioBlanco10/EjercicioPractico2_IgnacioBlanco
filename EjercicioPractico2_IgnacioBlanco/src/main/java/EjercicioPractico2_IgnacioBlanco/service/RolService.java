/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico2_IgnacioBlanco.service;

import EjercicioPractico2_IgnacioBlanco.domain.Rol;
import EjercicioPractico2_IgnacioBlanco.repository.RolRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RolService {

    @Autowired
    private RolRepository rolRepository;

    public List<Rol> getRoles() {
        return rolRepository.findAll();
    }

    public Rol getRol(Rol rol) {
        return rolRepository.findById(rol.getId()).orElse(null);
    }

    public Rol getRolPorNombre(String nombre) {
        Optional<Rol> rol = rolRepository.findByNombre(nombre);
        return rol.orElse(null);
    }

    public void save(Rol rol) {
        rolRepository.save(rol);
    }

    public void delete(Rol rol) {
        rolRepository.delete(rol);
    }
}