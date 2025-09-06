package com.example.userservicecb.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity
public class Token extends BaseModel{
    private String value; //A.B.C
    private Date expiryDate;
    @ManyToOne
    private User user;
}
