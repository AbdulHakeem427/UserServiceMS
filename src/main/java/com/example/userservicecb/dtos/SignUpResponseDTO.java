package com.example.userservicecb.dtos;

import com.example.userservicecb.dtos.enums.ResponseStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignUpResponseDTO {
    public ResponseStatus responseStatus;
    public String message;
}
