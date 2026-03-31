package com.barberia_api.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod; // 🛡️ Importante para restringir por verbo HTTP
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                // 1. RUTAS PÚBLICAS (Nadie necesita token para intentar loguearse)
                .requestMatchers("/api/auth/**").permitAll()

                // 🛡️ 2. PERMISOS GRANULARES (Orden estricto)
                
                // a. Solo ADMIN puede ELIMINAR citas (Cierra la puerta a escalada de privilegios)
                .requestMatchers(HttpMethod.DELETE, "/api/v1/citas/**").hasRole("ADMIN")
                
                // b. ADMIN y TAKARA pueden hacer todo lo demás en citas (GET, POST, PUT)
                .requestMatchers("/api/v1/citas/**").hasAnyRole("ADMIN", "TAKARA")

                // c. Solo ADMIN puede ver, crear, editar o borrar clientes
                .requestMatchers("/api/v1/clientes/**").hasRole("ADMIN")

                // 3. RUTAS POR DEFECTO
                // Cualquier otra petición que no esté en la lista de arriba requiere token válido
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        
        // Dominios permitidos (Recuerda actualizar tu dominio real aquí cuando subas a producción)
        configuration.setAllowedOrigins(Arrays.asList("https://barberia-tominaga.chidosvlogs.workers.dev/", "http://localhost:5173")); 
        
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type"));
        configuration.setExposedHeaders(Arrays.asList("Authorization"));
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}