package com.ensak.ticketing_system.Repositories;

import com.ensak.ticketing_system.Entities.Organisation;
import com.ensak.ticketing_system.Entities.Users;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrganisationRepository extends JpaRepository<Organisation, Long> {
    List<Organisation> findByActiveTrue(Sort sort);
    List<Organisation> findByActiveFalse(Sort sort);
}
