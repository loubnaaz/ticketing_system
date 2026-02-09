package com.ensak.ticketing_system.Services.Interfaces;

import com.ensak.ticketing_system.DTO.TicketDTO;
import com.ensak.ticketing_system.DTO.UserDTO;

import java.util.List;

public interface IUserService {

    UserDTO addUser(UserDTO dto);
    UserDTO getUserById(Long id);
    List<UserDTO> getUserList();
    void deleteUserById(Long id);
    UserDTO updateUser(Long id, UserDTO dto);


}
