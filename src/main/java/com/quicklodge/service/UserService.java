package com.quicklodge.service;

import com.quicklodge.dto.ChangePasswordDTO;
import com.quicklodge.dto.UserDTO;

import java.util.List;

public interface UserService {
    
    UserDTO getCurrentUser();
    
    UserDTO getUserById(Long id);
    
    List<UserDTO> getAllUsers();
    
    UserDTO updateUser(UserDTO userDTO);
    
    void changePassword(ChangePasswordDTO changePasswordDTO);
    
    void deleteUser(Long id);
}
