package com.ensak.ticketing_system.Services;

public class UserDeactivationException extends RuntimeException {

    public UserDeactivationException(String message) {
        super(message);
    }
}
