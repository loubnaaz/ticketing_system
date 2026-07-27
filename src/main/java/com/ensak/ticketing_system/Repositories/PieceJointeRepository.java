package com.ensak.ticketing_system.Repositories;

import com.ensak.ticketing_system.Entities.PieceJointe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PieceJointeRepository extends JpaRepository<PieceJointe, Long> {
    long countByResponseResponseId(Long responseId);
}