package com.quicklodge.service;

import com.quicklodge.dto.LoginDTO;
import com.quicklodge.dto.RegisterDTO;
import com.quicklodge.dto.TokenDTO;

public interface AuthService {
    
    TokenDTO login(LoginDTO loginDTO);
    
    TokenDTO register(RegisterDTO registerDTO);
}
