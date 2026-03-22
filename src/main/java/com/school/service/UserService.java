package com.school.service;

import com.school.dto.UserDTO;
import com.school.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    
    UserDTO createUser(UserDTO userDTO);
    
    UserDTO updateUser(Long id, UserDTO userDTO);
    
    Optional<UserDTO> getUserById(Long id);
    
    Optional<UserDTO> getUserByUsername(String username);
    
    Optional<UserDTO> getUserByEmail(String email);
    
    List<UserDTO> getAllUsers();
    
    List<UserDTO> getUsersByRole(User.UserRole role);
    
    List<UserDTO> getActiveUsers();
    
    void deleteUser(Long id);
    
    boolean existsByUsername(String username);
    
    boolean existsByEmail(String email);
    
    UserDTO updateUserStatus(Long id, Boolean isActive);
    
    List<UserDTO> searchUsersByName(String name);
    
    long countUsersByRole(User.UserRole role);
    
    UserDTO getUserWithStats(Long id);
}
