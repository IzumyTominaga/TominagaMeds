package com.barberia_api.security;

import com.barberia_api.model.Usuario;
import com.barberia_api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:8383") 
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private JwtService jwtService;
    
    @Autowired
    private PasswordEncoder encoder;

    // Comentamos el servicio de intentos para evitar el bloqueo por pruebas previas
    // @Autowired
    // private LoginAttemptService loginAttemptService;

    @PostMapping(value = "/login", consumes = "application/json")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            String username = loginRequest.getUsername();
            String password = loginRequest.getPassword();

            System.out.println("--- Intento de Login ---");
            System.out.println("Usuario: " + username);

            if (username == null || password == null) {
                return ResponseEntity.badRequest()
                        .body(Map.of("error", "Faltan campos obligatorios: username o password"));
            }

            // Buscamos al usuario en la base de datos
            Usuario user = usuarioRepo.findByUsername(username).orElse(null);

            if (user == null) {
                System.out.println("❌ Resultado: Usuario no encontrado en la DB");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("error", "Usuario no existe"));
            }

            System.out.println("✅ Usuario encontrado. Verificando contraseña...");

            // Verificamos si la contraseña coincide (usando el encoder configurado)
            if (encoder.matches(password, user.getPassword())) {
                System.out.println("✅ Contraseña correcta. Generando Token...");
                
                String token = jwtService.generarToken(user);
                
                System.out.println("🚀 Token generado con éxito. Login completado.");
                return ResponseEntity.ok(Map.of("token", token));
            } else {
                System.out.println("❌ Resultado: Contraseña incorrecta");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("error", "Usuario o contraseña incorrectos"));
            }

        } catch (Exception e) {
            // Este bloque nos dirá si el error 400 es por un fallo interno (como el JWT)
            System.err.println("🔥 ERROR CRÍTICO EN AUTHCONTROLLER: " + e.getMessage());
            e.printStackTrace(); 
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error interno del servidor: " + e.getMessage()));
        }
    }
}