package com.fittrack.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // ✅ Define un usuario y contraseña en memoria
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
        UserDetails admin = User.builder()
                .username("admin@fittrack.com")
                .password(encoder.encode("123456")) // tu contraseña
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(admin);
    }

    // ✅ Codificador de contraseñas
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ✅ Configuración de rutas y autenticación
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Deshabilitado para desarrollo
                .authorizeHttpRequests(auth -> auth
                        // Solo el endpoint /api/** requiere autenticación
                        .requestMatchers("/api/**").authenticated()
                        // Archivos estáticos o login HTML (por si usas vista web)
                        .requestMatchers("/login", "/css/**", "/js/**").permitAll()
                        // Cualquier otra ruta queda libre (opcional)
                        .anyRequest().permitAll()
                )
                // Habilita autenticación básica para Retrofit/Android
                .httpBasic(httpBasic -> {})
                // Desactiva login HTML (evita redirecciones /login)
                .formLogin(form -> form.disable())
                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                );

        return http.build();
    }
}
