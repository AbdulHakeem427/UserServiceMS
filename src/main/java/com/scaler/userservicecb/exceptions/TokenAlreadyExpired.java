package com.scaler.userservicecb.exceptions;

public class TokenAlreadyExpired extends Exception{
    public TokenAlreadyExpired(String message) {
        super(message);
    }
}
