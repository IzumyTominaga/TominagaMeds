package com.barberia_api.security;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class LoginAttemptService {

    // Máximo de intentos permitidos antes de bloquear
    private final int MAX_ATTEMPT = 5;
    
    // Un mapa en memoria para guardar el usuario y sus intentos fallidos
    private Map<String, Integer> attemptsCache = new ConcurrentHashMap<>();

    // Si el usuario hace login exitoso, limpiamos su historial de fallos
    public void loginSucceeded(String key) {
        attemptsCache.remove(key);
    }

    // Si falla, sumamos 1 a su contador
    public void loginFailed(String key) {
        int attempts = attemptsCache.getOrDefault(key, 0);
        attempts++;
        attemptsCache.put(key, attempts);
    }

    // Comprobamos si el usuario ya superó el límite
    public boolean isBlocked(String key) {
        return attemptsCache.getOrDefault(key, 0) >= MAX_ATTEMPT;
    }
}