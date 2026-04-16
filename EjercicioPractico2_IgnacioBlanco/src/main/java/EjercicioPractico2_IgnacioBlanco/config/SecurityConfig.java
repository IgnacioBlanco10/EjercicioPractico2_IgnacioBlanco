/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico2_IgnacioBlanco.config;

import EjercicioPractico2_IgnacioBlanco.service.UsuarioSecurityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

@Configuration
public class SecurityConfig {

    @Autowired
    private UsuarioSecurityService usuarioSecurityService;

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider =
                new DaoAuthenticationProvider(usuarioSecurityService);
        return authProvider;
    }

    @Bean
    public AuthenticationSuccessHandler loginSuccessHandler() {
        return (request, response, authentication) -> {
            var authorities = authentication.getAuthorities();

            for (var authority : authorities) {
                String rol = authority.getAuthority();

                if (rol.equals("ROLE_ADMIN")) {
                    response.sendRedirect("/roles");
                    return;
                }

                if (rol.equals("ROLE_ORGANIZADOR")) {
                    response.sendRedirect("/eventos");
                    return;
                }

                if (rol.equals("ROLE_CLIENTE")) {
                    response.sendRedirect("/eventos");
                    return;
                }
            }

            response.sendRedirect("/");
        };
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authenticationProvider(authenticationProvider())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/login", "/registro", "/registro/**", "/css/**", "/js/**", "/images/**").permitAll()
                .requestMatchers("/roles/**", "/usuarios/**").hasRole("ADMIN")
                .requestMatchers("/eventos/nuevo", "/eventos/guardar", "/eventos/modificar/**", "/eventos/eliminar/**")
                    .hasAnyRole("ADMIN", "ORGANIZADOR")
                .requestMatchers("/eventos/**").hasAnyRole("ADMIN", "ORGANIZADOR", "CLIENTE")
                .requestMatchers("/consultas/**").hasAnyRole("ADMIN", "ORGANIZADOR")
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .successHandler(loginSuccessHandler())
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            )
            .exceptionHandling(exception -> exception
                .accessDeniedPage("/acceso-denegado")
            )
            .csrf(csrf -> csrf.disable());

        return http.build();
    }
}