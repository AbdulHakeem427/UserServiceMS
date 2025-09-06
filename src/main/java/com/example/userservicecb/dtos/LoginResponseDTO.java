package com.example.userservicecb.dtos;


import com.example.userservicecb.dtos.enums.ResponseStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponseDTO {
    public String tokenValue; //A.B.C
    public ResponseStatus responseStatus;
}
