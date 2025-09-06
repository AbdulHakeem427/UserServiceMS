package com.example.userservicecb.dtos;

import com.example.userservicecb.dtos.enums.ResponseStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LogoutResponseDTO {
    public boolean tokenHasBeenDeleted;
    public ResponseStatus responseStatus;
}
