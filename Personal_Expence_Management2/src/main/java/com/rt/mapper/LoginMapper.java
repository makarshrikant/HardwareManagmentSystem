package com.rt.mapper;

import com.rt.Dto.LoginDto;
import com.rt.Entity.UserEntity;

public class LoginMapper {

    // Convert DTO to Entity
    public static UserEntity toEntity(LoginDto dto) {
        if (dto == null) return null;

        UserEntity user = new UserEntity();
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setRole(dto.getRole());
        return user;
    }

    // Convert Entity to DTO
    public static LoginDto toDto(UserEntity user) {
//        if (user == null) return null;

        return new LoginDto(
            user.getEmail(),
            user.getPassword(),
            user.getRole()
        );
    }
}
