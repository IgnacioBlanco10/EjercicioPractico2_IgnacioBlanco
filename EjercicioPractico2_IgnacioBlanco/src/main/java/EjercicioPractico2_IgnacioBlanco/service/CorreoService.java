/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico2_IgnacioBlanco.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class CorreoService {

    @Autowired
    private JavaMailSender mailSender;

    public void enviarCorreoBienvenida(String destino, String nombreUsuario) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setTo(destino);
        mensaje.setSubject("Bienvenido a la Plataforma de Eventos");
        mensaje.setText("Hola " + nombreUsuario + ",\n\n"
                + "Tu registro en la plataforma de eventos fue realizado correctamente.\n"
                + "Ya puedes iniciar sesión con tu correo y contraseña.\n\n"
                + "Saludos.");
        mailSender.send(mensaje);
    }
}