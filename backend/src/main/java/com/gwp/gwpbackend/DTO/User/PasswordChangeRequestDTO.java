package com.gwp.gwpbackend.DTO.User;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PasswordChangeRequestDTO {
    private String oldPassword;
    private String newPassword;
}
