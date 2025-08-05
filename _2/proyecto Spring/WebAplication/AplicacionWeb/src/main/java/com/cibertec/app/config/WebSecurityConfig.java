package com.cibertec.app.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import com.cibertec.app.serviceImpl.UsuarioDetailsServiceImpl;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    @Autowired
    private UsuarioDetailsServiceImpl usuarioDetailsService;


    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login", "/registro", "/css/**").permitAll()
                .requestMatchers("/perfil").authenticated()

                // Rutas para CLIENTE
                .requestMatchers(
                    "/reserva/nueva", "/reserva/guardar", "/reserva/**",
                    "/servicios/catalogo", "/servicios/tipo/**",
                    "/servicios/*/horarios", "/servicios/reservar"
                ).hasAnyRole("CLIENTE", "ADMIN")

                // Rutas exclusivas para ADMIN
                .requestMatchers("/reportes/**", "/servicios/reporte/**").hasRole("ADMIN")
                .requestMatchers("/admin/reservas-servicios/**").hasRole("ADMIN")


                // Cualquier otra ruta debe estar autenticada
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/menu", true)
                .permitAll()
            )
            .logout(logout -> logout.permitAll());

        return http.build();
    }

    // Sin encriptar, usa NoOpPasswordEncoder
    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        return http.getSharedObject(AuthenticationManagerBuilder.class)
            .userDetailsService(usuarioDetailsService)
            .passwordEncoder(passwordEncoder())
            .and()
            .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance(); // SIN encriptar
    }
}