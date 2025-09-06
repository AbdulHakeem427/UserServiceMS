package com.example.userservicecb.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ValidateTokenRequestDTO {
    public String tokenValue;
    public Long userId;
}
