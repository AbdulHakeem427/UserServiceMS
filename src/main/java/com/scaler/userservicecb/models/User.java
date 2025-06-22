package com.scaler.userservicecb.models;

import com.scaler.userservicecb.models.enums.UserStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

import java.security.PrivateKey;
import java.util.List;
@Getter
@Setter
@Entity
public class User extends BaseModel{
    private String name;
    private String email;
    private String hashedPassword;
    @Enumerated
    @ManyToMany(fetch = FetchType.EAGER)
    private List<Role> roles;
    private UserStatus userStatus;
}
