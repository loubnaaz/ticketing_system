package com.ensak.ticketing_system.Controllers;


import com.ensak.ticketing_system.DTO.requests.user.UserRequestDTO;

import com.ensak.ticketing_system.DTO.responses.Authentication.ProfileResponseDTO;
import com.ensak.ticketing_system.DTO.responses.user.AgentWorkloadDTO;
import com.ensak.ticketing_system.DTO.responses.user.CustomerProfileDTO;
import com.ensak.ticketing_system.DTO.responses.user.UserResponseDTO;
import com.ensak.ticketing_system.Entities.Users;
import com.ensak.ticketing_system.Services.DashboardService;
import com.ensak.ticketing_system.Services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userservice;

    public UserController(UserService userservice) {
        this.userservice = userservice;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/add-user")
    public ResponseEntity<UserResponseDTO> addOneUser(
            @RequestBody UserRequestDTO userRequestDTO) {

        UserResponseDTO user =
                userservice.addUser(userRequestDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(user);
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/update-user/{id}")
    ResponseEntity<Void> updateOneUser(@PathVariable Long id , @RequestBody UserRequestDTO userRequestDTO) {
        userservice.updateUser(id, userRequestDTO);
        return ResponseEntity.ok().build();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteUserById(@PathVariable Long id) {
        userservice.deleteUserById(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/active")
    public ResponseEntity<List<UserResponseDTO>> getActiveUsers() {

        return ResponseEntity.ok(
                userservice.getActiveUsers()
        );
    }
    //get users
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/inactive")
    public ResponseEntity<List<UserResponseDTO>> getInactiveUsers() {

        return ResponseEntity.ok(
                userservice.getInactiveUsers()
        );
    }

    //deactivate user
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivateUser(
            @PathVariable Long id) {

        userservice.deactivateUser(id);

        return ResponseEntity.ok().build();
    }

    //restaure user
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/activate")
    public ResponseEntity<Void> activateUser(
            @PathVariable Long id) {

        userservice.activateUser(id);

        return ResponseEntity.ok().build();
    }



    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/all")
    ResponseEntity<List<UserResponseDTO>> getAllUsers() {
       // System.out.println("IN CONTROLLER ");
        List<UserResponseDTO> users = userservice.getUserList();
        //System.out.println("USER IN CONTEXT: " +   SecurityContextHolder.getContext().getAuthentication());
        return ResponseEntity.ok(users);
    }


    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {

        UserResponseDTO  userResponseDTO = userservice.getUserById(id);
        //System.out.println("Mapped DTOs: " + userResponseDTO);
        return ResponseEntity.ok(userResponseDTO);
    }
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT', 'DEMANDEUR')")
    @GetMapping("/profile")
    public ResponseEntity<ProfileResponseDTO> authenticatedUser(Authentication authentication) {

        Users currentUser = (Users) authentication.getPrincipal();

        ProfileResponseDTO response = new ProfileResponseDTO();

        response.setId(currentUser.getId());
        response.setFirstName(currentUser.getFirstName());
        response.setLastName(currentUser.getLastName());
        response.setEmail(currentUser.getEmail());
        response.setUsername(currentUser.getUsername());
        response.setRole(currentUser.getRole().name());
        response.setAvailable(currentUser.getAvailable());

        return ResponseEntity.ok(response);
    }
    //detailed profile
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    @GetMapping("/{id}/profile")
    public ResponseEntity<CustomerProfileDTO> getCustomerProfile(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                userservice.getCustomerProfile(id));
    }

}



