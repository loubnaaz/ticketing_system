package com.ensak.ticketing_system.Services.Interfaces;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface IPieceJointeService {

    void addPieceJointeToResponse(
            Long responseId,
            MultipartFile file
    ) throws IOException;

    void addPieceJointeToTicket(
            Long ticketId,
            MultipartFile file
    ) throws IOException;
}