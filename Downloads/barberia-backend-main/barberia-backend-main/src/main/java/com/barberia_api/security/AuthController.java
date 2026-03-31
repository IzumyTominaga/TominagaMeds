package com.barberia_api.security;

import com.barberia_api.model.Usuario;
import com.barberia_api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @Autowired
    private JwtService jwtService;

    // Inyectamos nuestro nuevo escudo
    @Autowired
    private LoginAttemptService loginAttemptService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginRequest) {
        String username = loginRequest.get("username");
        String password = loginRequest.get("password");

        // 1. Verificamos si el usuario está bloqueado ANTES de ir a la base de datos
        if (loginAttemptService.isBlocked(username)) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
                    .body(Map.of("error", "Demasiados intentos fallidos. Cuenta bloqueada temporalmente."));
        }

        // 2. Buscamos al usuario (si no existe, también lo contamos como fallo para despistar al atacante)
        Usuario user = usuarioRepo.findByUsername(username).orElse(null);

        if (user == null) {
            loginAttemptService.loginFailed(username);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Credenciales inválidas"));
        }

        // 3. Comparamos la contraseña
        if (encoder.matches(password, user.getPassword())) {
            // ¡Éxito! Limpiamos el registro de fallos
            loginAttemptService.loginSucceeded(username);
            
            String token = jwtService.generarToken(user);
            return ResponseEntity.ok(Map.of("token", token));
        } else {
            // ¡Fallo! Registramos el intento
            loginAttemptService.loginFailed(username);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Credenciales inválidas"));
        }
    }
}