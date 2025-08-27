package com.microservicios.marketplacemicroservicios.service;

import com.microservicios.marketplacemicroservicios.dto.UserDTO;

import java.util.List;

public interface UserService {
    UserDTO createUser(UserDTO dto);
    List<UserDTO> getUsers();
    UserDTO getUser(Long id);
    UserDTO updateUser(Long id, UserDTO dto);
    void deleteUser(Long id);
}