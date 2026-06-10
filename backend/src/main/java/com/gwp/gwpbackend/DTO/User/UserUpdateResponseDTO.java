package com.gwp.gwpbackend.DTO.User;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserUpdateResponseDTO {
    private String userId;
    private String email;
    private String nickname;
    private String message;
}
