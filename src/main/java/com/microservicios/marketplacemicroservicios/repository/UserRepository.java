package com.microservicios.marketplacemicroservicios.repository;

import com.microservicios.marketplacemicroservicios.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
}
