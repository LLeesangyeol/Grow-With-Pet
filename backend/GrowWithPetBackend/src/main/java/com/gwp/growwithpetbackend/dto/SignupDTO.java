package com.gwp.growwithpetbackend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignupDTO {
    private String userId;
    private String email;
    private String password;
    private String nickname;
}