package com.gwp.gwpbackend.DTO.User;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserUpdateRequestDTO {
    private String email;
    private String nickname;
}
