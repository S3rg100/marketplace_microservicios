package com.microservicios.marketplacemicroservicios.service.impl;

import com.microservicios.marketplacemicroservicios.dto.UserDTO;
import com.microservicios.marketplacemicroservicios.mapper.UserMapper;
import com.microservicios.marketplacemicroservicios.model.User;
import com.microservicios.marketplacemicroservicios.repository.UserRepository;
import com.microservicios.marketplacemicroservicios.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository repo;
    private final UserMapper mapper;

    public UserServiceImpl(UserRepository repo, UserMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public UserDTO createUser(UserDTO dto) {
        if (repo.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("El email ya está registrado: " + dto.getEmail());
        }
        User entity = mapper.toEntity(dto);
        User saved = repo.save(entity);
        return mapper.toDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> getUsers() {
        return repo.findAll().stream().map(mapper::toDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public UserDTO getUser(Long id) {
        User u = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado: " + id));
        return mapper.toDTO(u);
    }

    @Override
    public UserDTO updateUser(Long id, UserDTO dto) {
        User u = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado: " + id));

        mapper.updateEntity(u, dto); // no toca id ni creationDate; password no existe en DTO

        User saved = repo.save(u);
        return mapper.toDTO(saved);
    }

    @Override
    public void deleteUser(Long id) {
        if (!repo.existsById(id)) {
            throw new EntityNotFoundException("Usuario no encontrado: " + id);
        }
        repo.deleteById(id);
    }
}
