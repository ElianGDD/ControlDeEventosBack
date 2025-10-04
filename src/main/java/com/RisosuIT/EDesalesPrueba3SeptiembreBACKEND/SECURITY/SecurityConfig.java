package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.SECURITY;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
@Configuration
public class SecurityConfig {

    @Autowired
    JwtUtil jwtUtil;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(crsf -> crsf.disable())
                .authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.GET, "/Usuarios").permitAll()
                .requestMatchers(HttpMethod.GET, "/Usuarios/GetUsuario").permitAll()
                .requestMatchers(HttpMethod.GET,"/Usuarios/GetAllRoles").permitAll()
                .requestMatchers(HttpMethod.GET,"/Usuarios/GetAllEventosAuditoria").permitAll()
                .requestMatchers(HttpMethod.GET,"/Usuarios/GetEvento").permitAll()
                .requestMatchers(HttpMethod.GET,"/Usuarios/GetEstadoUsuario").permitAll()
                .requestMatchers(HttpMethod.POST, "/Usuarios/PostUsuario").permitAll()
                .requestMatchers(HttpMethod.POST, "/Usuarios/login").permitAll()
                .requestMatchers(HttpMethod.POST,"/Usuarios/PostEvento").permitAll()
                .requestMatchers(HttpMethod.POST,"/api/password/forgot").permitAll()
                .requestMatchers(HttpMethod.POST,"/api/password/Reset").permitAll()
                .requestMatchers(HttpMethod.POST,"/SendEmail").permitAll()
                .requestMatchers(HttpMethod.GET,"/SendEmail/Confirm").permitAll()
                .requestMatchers(HttpMethod.DELETE, "/Usuarios/DeleteUsuario").permitAll()
                .requestMatchers(HttpMethod.DELETE,"/Usuarios/DeleteEvento").permitAll()
                .requestMatchers(HttpMethod.PUT, "/Usuarios/PutUsuario").permitAll()
                .requestMatchers(HttpMethod.PUT, "/Usuarios/PutEvento").permitAll()
                .anyRequest().authenticated()
                ).addFilterBefore(new JwtAuthenticationFilter(jwtUtil),
                        org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

}
