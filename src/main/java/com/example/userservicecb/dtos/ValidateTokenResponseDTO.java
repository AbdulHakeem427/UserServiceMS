package com.example.userservicecb.dtos;

import com.example.userservicecb.dtos.enums.ResponseStatus;
import com.example.userservicecb.dtos.enums.TokenVerificationStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ValidateTokenResponseDTO {
    public TokenVerificationStatus tokenVerificationStatus;
    public ResponseStatus responseStatus;
}
