package com.rt.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.rt.Dto.LoginDto;
import com.rt.Entity.UserEntity;
import com.rt.repostory.UserRepository;
import com.rt.service.LoginService;

@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public boolean validateUser(LoginDto loginDto) {
        UserEntity user = userRepository.findByEmailAndPasswordAndRole(
                loginDto.getEmail(),
                loginDto.getPassword(),
                loginDto.getRole()
        );
        if(user != null) {
        	return true;
        }
        return false;
    }
}
