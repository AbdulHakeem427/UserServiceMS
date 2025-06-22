package com.scaler.userservicecb.dtos;

import com.scaler.userservicecb.models.User;

public class UserDTO {
    public Long userId;
    public String name;

    public UserDTO(User user) {
        this.userId = user.getId();
        this.name = user.getName();
    }
}
