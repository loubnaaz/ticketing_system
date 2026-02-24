package com.ensak.ticketing_system.exception.handler;

import com.ensak.ticketing_system.exception.OrganisationHasUsersException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(OrganisationHasUsersException.class)
    public ResponseEntity<Map<String, Object>> handleOrganisationHasUsers(
            OrganisationHasUsersException ex) {

        Map<String, Object> body = new HashMap<>();
        body.put("error", "ORGANISATION_HAS_USERS");
        body.put("message", ex.getMessage());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }
}
