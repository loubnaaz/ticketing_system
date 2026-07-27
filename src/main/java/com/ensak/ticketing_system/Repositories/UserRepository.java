package com.ensak.ticketing_system.Repositories;

import com.ensak.ticketing_system.DTO.responses.user.UserResponseDTO;
import com.ensak.ticketing_system.Entities.Role;
import com.ensak.ticketing_system.Entities.Users;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<Users, Long> {

    Optional<Users> findByEmail(String email);
   // List<Users> findByRole(Role role);

   // Récupérer uniquement les agents disponibles
   List<Users> findByRoleAndAvailableTrue(Role role);

    // Optional<Users> findByUsername(String username);
    List<Users> findByActiveTrue(Sort sort);

    List<Users> findByActiveFalse(Sort sort);
    //prevent deactivating the last admin.
    long countByRoleAndActiveTrue(Role role);

    long countByRole(Role role);
    List<Users> findByRole(Role role);
}
