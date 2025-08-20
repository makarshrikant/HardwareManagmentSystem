package com.rt.service;

import com.rt.Dto.LoginDto;

public interface LoginService {
    boolean validateUser(LoginDto loginDto);
}
