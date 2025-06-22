package com.scaler.userservicecb.dtos;

import com.scaler.userservicecb.dtos.enums.ResponseStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignUpResponseDTO {
    public ResponseStatus responseStatus;
    public String message;
}
