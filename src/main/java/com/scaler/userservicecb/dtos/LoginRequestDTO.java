package com.scaler.userservicecb.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequestDTO {
    public String email;
    public String password;
}
