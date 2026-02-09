package com.ensak.ticketing_system.Controllers;

import com.ensak.ticketing_system.DTO.TicketDTO;
import com.ensak.ticketing_system.DTO.UserDTO;
import com.ensak.ticketing_system.Services.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userservice;

    public UserController(UserService userservice) {

        this.userservice = userservice;
    }

    @GetMapping("/all")
    public List<UserDTO> getUserList(){

        return userservice.getUserList();
    }

    @GetMapping("/{id}")
    public UserDTO getUserById(@PathVariable Long id) {

        return userservice.getUserById(id);
    }

    @PostMapping ("/add-user")
    public UserDTO create(@RequestBody UserDTO userDTO) {
        System.out.println("ROLE = " + userDTO.getRole()+" " + "nom = " + userDTO.getNom()+" " + "email = " + userDTO.getEmail()+" " + "prenom= " + userDTO.getPrenom()+" " + "DateCreation= " + userDTO.getDateCreation() );
        return userservice.addUser(userDTO);
    }



    @PutMapping("/update-user/{id}")
    public UserDTO UpdateUser(@PathVariable Long id , @RequestBody UserDTO userDTO){
        return userservice.updateUser(id, userDTO);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userservice.deleteUserById(id);
    }

}
