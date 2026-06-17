package com.gwp.gwpbackend.DTO.Auth;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignupRequestDTO {
    private String userId;
    private String email;
    private String userPassword;
    private String nickname;

}
