package com.ensak.ticketing_system.Services.Interfaces;


import com.ensak.ticketing_system.DTO.requests.user.UserRequestDTO;
import com.ensak.ticketing_system.DTO.responses.user.UserResponseDTO;
import com.ensak.ticketing_system.Entities.Users;

import java.util.List;

public interface IUserService {

    //performing fonctionnalities to database (use request)

    UserResponseDTO addUser(UserRequestDTO dto);

    //void updateUser(UserRequestDTO userRequestDTO);

    void updateUser(Long id, UserRequestDTO userRequestDTO);

    void deleteUserById(Long id);

    //querying the database (use response)
    List<UserResponseDTO> getUserList();
    UserResponseDTO getUserById(Long id);

    List<UserResponseDTO> getActiveUsers();

    List<UserResponseDTO> getInactiveUsers();

    void deactivateUser(Long id);

    void activateUser(Long id);
}
