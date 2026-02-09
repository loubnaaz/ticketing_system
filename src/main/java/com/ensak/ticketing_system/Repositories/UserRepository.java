package com.ensak.ticketing_system.Repositories;

import com.ensak.ticketing_system.Entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Users, Long> {


}
