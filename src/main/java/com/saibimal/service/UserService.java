package com.saibimal.service;

import com.saibimal.dto.UserDTO;
import com.saibimal.model.User;

import java.util.List;

public interface UserService {

    UserDTO create(UserDTO dto);

    UserDTO findById(Long id);

    List<UserDTO> findAll();

    UserDTO update(Long id, UserDTO dto);

    void delete(Long id);

    List<UserDTO> searchByName(String name);

    List<UserDTO> findByRole(User.Role role);
}
