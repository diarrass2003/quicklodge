package com.quicklodge.mapper;

import com.quicklodge.dto.UserDTO;
import com.quicklodge.entity.User;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class UserMapper {
    
    @Autowired
    private ModelMapper modelMapper;
    
    public UserDTO toDTO(User user) {
        UserDTO dto = modelMapper.map(user, UserDTO.class);
        if (user.getRoles() != null) {
            dto.setRoles(user.getRoles().stream()
                    .map(role -> role.getName().name())
                    .collect(Collectors.toSet()));
        }
        return dto;
    }
    
    public User toEntity(UserDTO dto) {
        return modelMapper.map(dto, User.class);
    }
}
