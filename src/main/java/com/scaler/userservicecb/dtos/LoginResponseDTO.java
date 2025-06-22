package com.scaler.userservicecb.dtos;


import com.scaler.userservicecb.dtos.enums.ResponseStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponseDTO {
    public String tokenValue; //A.B.C
    public ResponseStatus responseStatus;
}
