package com.gwp.gwpbackend.DTO.Auth;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SignupResponseDTO {
    private String userId;
    private String email;
    private String nickname;
}
