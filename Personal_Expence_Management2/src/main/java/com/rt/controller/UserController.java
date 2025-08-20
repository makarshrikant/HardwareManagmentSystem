package com.rt.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.rt.Dto.LoginDto;
import com.rt.service.LoginService;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class UserController {
@Autowired
private LoginService loginService;
    @PostMapping("/loginService")
    public boolean login(@RequestBody LoginDto dto) {
        // You can add actual login logic here
    	boolean isUser=loginService.validateUser(dto);
        System.out.println("Login received: " + dto.getEmail());
        return isUser;
    }
}
