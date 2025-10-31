package com.example.usuarios_ms.controller;

import com.example.usuarios_ms.model.User;
import com.example.usuarios_ms.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) { this.service = service; }

    // Consultar por id
    @GetMapping("/{id}")
    public ResponseEntity<User> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Consultar por nombre (parámetro query ?name=)
    @GetMapping
    public ResponseEntity<List<User>> getByName(@RequestParam(required = false, name = "name") String name) {
        if (name == null || name.isBlank()) {
            return ResponseEntity.ok(service.findAll());
        } else {
            return ResponseEntity.ok(service.findByNombre(name));
        }
    }

    // Endpoint para crear usuario (útil para pruebas)
    @PostMapping
    public ResponseEntity<User> create(@RequestBody User user) {
        User saved = service.save(user);
        return ResponseEntity.ok(saved);
    }
}
