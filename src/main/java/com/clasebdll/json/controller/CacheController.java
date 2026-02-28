package com.clasebdll.json.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/cache")
@Tag(name = "Cache", description = "API para verificar caché de Redis")
public class CacheController {
    private final RedisTemplate<String, Object> redisTemplate;

    public CacheController(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @GetMapping("/keys")
    @Operation(summary = "Ver claves en caché", description = "Muestra todas las claves almacenadas en Redis")
    public ResponseEntity<Set<String>> getCacheKeys() {
        return ResponseEntity.ok(redisTemplate.keys("*"));
    }

    @DeleteMapping("/clear")
    @Operation(summary = "Limpiar caché", description = "Elimina todas las claves de Redis")
    public ResponseEntity<String> clearCache() {
        Set<String> keys = redisTemplate.keys("*");
        if (keys != null && !keys.isEmpty()) {
            redisTemplate.delete(keys);
        }
        return ResponseEntity.ok("Caché limpiada");
    }
}
