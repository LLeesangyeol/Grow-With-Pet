package com.gwp.growwithpetbackend.controller;

import com.gwp.growwithpetbackend.dto.SignupDTO;
import com.gwp.growwithpetbackend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/signup")
    public String signup(@RequestBody SignupDTO request){

        userService.signup(request);

        return "회원가입 성공";
    }
}