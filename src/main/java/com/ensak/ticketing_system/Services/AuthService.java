package com.ensak.ticketing_system.Services;


import com.ensak.ticketing_system.DTO.requests.Authentication.LoginRequestDTO;
import com.ensak.ticketing_system.DTO.requests.Authentication.SignupRequestDto;
import com.ensak.ticketing_system.DTO.VerifyUserDto;
import com.ensak.ticketing_system.DTO.responses.Authentication.AuthenticationResponse;
import com.ensak.ticketing_system.DTO.responses.Authentication.SignupResponseDto;
import com.ensak.ticketing_system.Entities.*;
import com.ensak.ticketing_system.Repositories.OrganisationRepository;
import com.ensak.ticketing_system.Repositories.UserRepository;
import com.ensak.ticketing_system.security.JwtService;
import jakarta.mail.MessagingException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final EmailService emailService;
    private final ModelMapper mapper;
    private final NotificationService notificationService;


    public AuthService(
            UserRepository userRepository,
            AuthenticationManager authenticationManager,
            PasswordEncoder passwordEncoder,
            EmailService emailService,
            ModelMapper mapper,
            NotificationService notificationService

    ) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
        this.mapper = mapper;
        this.notificationService=notificationService;
    }

    @Autowired
    private OrganisationRepository organisationRepository;


    public SignupResponseDto signup(SignupRequestDto input) {

        // Convert DTO -> Entity
        Demandeur user = mapper.map(input, Demandeur.class);

        // Encode password
        user.setPassword(passwordEncoder.encode(input.getPassword()));

        // Default role
        user.setRole(Role.DEMANDEUR);

        // Set organisation
        Organisation organisation = organisationRepository
                .findById(input.getOrganisationId())
                .orElseThrow(() ->
                        new RuntimeException("Organisation not found")
                );

        user.setOrganisation(organisation);
        // Verification fields
        notificationService.initializeVerification( user, Duration.ofMinutes(15) );

        // Save
        Users savedUser = userRepository.save(user);
        // Send email

        notificationService.sendVerificationEmail(user);
        // Entity -> ResponseDTO
        return mapper.map(savedUser, SignupResponseDto.class);
    }


    public void verifyUser(VerifyUserDto input) {
        Optional<Users> optionalUser = userRepository.findByEmail(input.getEmail());
        if (optionalUser.isPresent()) {
            Users user = optionalUser.get();
            if (user.getVerificationCodeExpiresAt().isBefore(LocalDateTime.now())) {
                throw new RuntimeException("Verification code has expired");
            }
            if (user.getVerificationCode().equals(input.getVerificationCode())) {
                user.setEnabled(true);
                user.setVerificationCode(null);
                user.setVerificationCodeExpiresAt(null);
                userRepository.save(user);
            } else {
                throw new RuntimeException("Invalid verification code");
            }
        } else {
            throw new RuntimeException("User not found");
        }
    }

    public void resendVerificationCode(String email) {
        Optional<Users> optionalUser = userRepository.findByEmail(email);
        // System.out.println("resend code service 1");
        if (optionalUser.isPresent()) {
            Users user = optionalUser.get();
            if (user.isEnabled()) {
                throw new RuntimeException("Account is already verified");
            }
            notificationService.initializeVerification( user, Duration.ofMinutes(15) );
            notificationService.sendVerificationEmail(user);
            userRepository.save(user);
        } else {
            throw new RuntimeException("User not found");
        }
    }

    public Users authenticate(LoginRequestDTO input) {
        // 1. Find user
        Users user = userRepository.findByEmail(input.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Check verification
        if (!user.isEnabled()) {
            throw new RuntimeException("Account not verified. Please verify your account.");
        }
        if (!user.isActive()) {

            throw new RuntimeException(
                    "Compte désactivé. Veuillez contacter un administrateur."
            );
        }
        // 3. Authenticate credentials
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        input.getEmail(),
                        input.getPassword()
                )
        );

        // 4. Map entity → DTO
        //return mapper.map(user, LoginResponseDTO.class);
        // Return ENTITY to not query the database twice in controller
        // because we need to get the email for JWT
        return user;
    }




}
