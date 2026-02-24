package com.ensak.ticketing_system.Repositories;

import com.ensak.ticketing_system.Entities.Organisation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganisationRepository extends JpaRepository<Organisation, Long> {

}
