package com.ensak.ticketing_system.Controllers;


import com.ensak.ticketing_system.DTO.VerifyUserDto;
import com.ensak.ticketing_system.DTO.requests.Authentication.LoginRequestDTO;
import com.ensak.ticketing_system.DTO.requests.Authentication.SignupRequestDto;
import com.ensak.ticketing_system.DTO.responses.Authentication.LoginResponseDTO;
import com.ensak.ticketing_system.DTO.responses.Authentication.ProfileResponseDTO;
import com.ensak.ticketing_system.DTO.responses.Authentication.SignupResponseDto;
import com.ensak.ticketing_system.Entities.Users;
import com.ensak.ticketing_system.Repositories.UserRepository;
import com.ensak.ticketing_system.Services.AuthService;
import com.ensak.ticketing_system.security.JwtService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RequestMapping("/auth")
@RestController
public class AuthenticationController {
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final AuthService authenticationService;
    private final ModelMapper mapper;

    public AuthenticationController(JwtService jwtService, UserRepository userRepository, AuthService authenticationService, ModelMapper mapper) {
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
        this.userRepository = userRepository;
        this.mapper = mapper;
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto> register(
            @Valid @RequestBody SignupRequestDto registerUserRequest
    ) {
        SignupResponseDto registeredUser =
                authenticationService.signup(registerUserRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(registeredUser);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @RequestBody LoginRequestDTO request
    ) {

        // 1. Authenticate user
        Users user = authenticationService.authenticate(request);

        // 2. Generate JWT token
       // System.out.println("EMAIL USED FOR TOKEN: " + user.getUsername());
        String jwtToken = jwtService.generateToken(user);

        // 3. Convert Entity -> DTO
        LoginResponseDTO response =
                new LoginResponseDTO();

        response.setEmail(user.getEmail());

        response.setUsername(user.getUsername());

        response.setRole(user.getRole().name());

        // 4. Add JWT info
        response.setToken(jwtToken);

        response.setExpiresIn(
                jwtService.getExpirationTime()
        );

        // 5. Return response
        return ResponseEntity.ok(response);
    }

    @PostMapping("/resend")
    public ResponseEntity<?> resendVerificationCode(@RequestParam String email) {
        try {
           // System.out.println("resend code controller");
            authenticationService.resendVerificationCode(email);

            Map<String, String> response = new HashMap<>();

            response.put(
                    "message",
                    "Verification code sent"
            );

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @PostMapping("/verify")
    public ResponseEntity<?> verifyUser(@RequestBody VerifyUserDto verifyUserDto) {
        try {
            authenticationService.verifyUser(verifyUserDto);
            Map<String, String> response = new HashMap<>();

            response.put(
                    "message",
                    "Account verified successfully"
            );

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}