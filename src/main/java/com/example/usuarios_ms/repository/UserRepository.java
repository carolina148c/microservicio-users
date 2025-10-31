package com.example.usuarios_ms.repository;

import com.example.usuarios_ms.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByNombreContainingIgnoreCase(String nombre);
}
