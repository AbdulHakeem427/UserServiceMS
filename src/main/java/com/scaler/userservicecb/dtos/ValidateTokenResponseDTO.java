package com.scaler.userservicecb.dtos;

import com.scaler.userservicecb.dtos.enums.ResponseStatus;
import com.scaler.userservicecb.dtos.enums.TokenVerificationStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ValidateTokenResponseDTO {
    public TokenVerificationStatus tokenVerificationStatus;
    public ResponseStatus responseStatus;
}
