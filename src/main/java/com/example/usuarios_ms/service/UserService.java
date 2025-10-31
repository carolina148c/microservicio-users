package com.example.usuarios_ms.service;

import com.example.usuarios_ms.model.User;
import com.example.usuarios_ms.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo) { this.repo = repo; }

    public Optional<User> findById(Long id) {
        return repo.findById(id);
    }

    public List<User> findByNombre(String nombre) {
        return repo.findByNombreContainingIgnoreCase(nombre);
    }

    public List<User> findAll() {
        return repo.findAll();
    }

    public User save(User u) {
        return repo.save(u);
    }
}
