package com.scaler.userservicecb.dtos;

import com.scaler.userservicecb.dtos.enums.ResponseStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LogoutResponseDTO {
    public boolean tokenHasBeenDeleted;
    public ResponseStatus responseStatus;
}
