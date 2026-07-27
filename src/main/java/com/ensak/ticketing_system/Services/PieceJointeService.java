package com.ensak.ticketing_system.Services;

import com.ensak.ticketing_system.Entities.PieceJointe;
import com.ensak.ticketing_system.Entities.Ticket;
import com.ensak.ticketing_system.Entities.TicketResponse;
import com.ensak.ticketing_system.Repositories.PieceJointeRepository;
import com.ensak.ticketing_system.Repositories.TicketRepository;
import com.ensak.ticketing_system.Repositories.TicketResponseRepository;
import com.ensak.ticketing_system.Services.Interfaces.IPieceJointeService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;


@Service
@RequiredArgsConstructor
@Transactional
public class PieceJointeService  implements IPieceJointeService {
    private final TicketRepository ticketRepository;
    private final TicketResponseRepository responseRepository;
    private final PieceJointeRepository pieceJointeRepository;

    @Override
    public void addPieceJointeToResponse(Long responseId,
                               MultipartFile file) throws IOException {

        TicketResponse response = responseRepository.findById(responseId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Réponse introuvable"));

        // Maximum 5 attachments
        if (response.getPiecesJointes().size() >= 5) {

            throw new IllegalStateException(
                    "Maximum 5 pièces jointes autorisées");
        }
        // Folder per response
        Path responseDir =
                Paths.get("uploads/responses/" + responseId);

        Files.createDirectories(responseDir);

        // Unique filename
        String originalName = file.getOriginalFilename()
                .replaceAll("\\s+", "_");

        String storedName =
                UUID.randomUUID() + "_" + originalName;

        Path filePath =
                responseDir.resolve(storedName);

        // Save file
        Files.copy(
                file.getInputStream(),
                filePath,
                StandardCopyOption.REPLACE_EXISTING);
        // Save metadata
        PieceJointe pj = new PieceJointe();
        pj.setNomOriginal(file.getOriginalFilename());
        pj.setNomStocke(storedName);
        pj.setTypeFichier(file.getContentType());
        pj.setTaille(file.getSize());
        pj.setUrl(
                "/uploads/responses/"
                        + responseId
                        + "/"
                        + storedName);
        pj.setResponse(response);
        PieceJointe saved = pieceJointeRepository.saveAndFlush(pj);

    }

    @Override
    public void addPieceJointeToTicket(Long ticketId,
                                         MultipartFile file) throws IOException {

        Ticket ticket =
                ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new EntityNotFoundException("ticket introuvable"));

        // Maximum 5 attachments
        if (ticket.getPiecesJointes().size() >= 5) {

            throw new IllegalStateException(
                    "Maximum 5 pièces jointes autorisées");
        }
        // Folder per response
        Path responseDir =
                Paths.get("uploads/tickets/" + ticketId);

        Files.createDirectories(responseDir);

        // Unique filename
        String originalName = file.getOriginalFilename()
                .replaceAll("\\s+", "_");

        String storedName =
                UUID.randomUUID() + "_" + originalName;

        Path filePath =
                responseDir.resolve(storedName);

        // Save file
        Files.copy(
                file.getInputStream(),
                filePath,
                StandardCopyOption.REPLACE_EXISTING);
        // Save metadata
        PieceJointe pj = new PieceJointe();
        pj.setNomOriginal(file.getOriginalFilename());
        pj.setNomStocke(storedName);
        pj.setTypeFichier(file.getContentType());
        pj.setTaille(file.getSize());
       pj.setUrl("/uploads/tickets/"+ ticketId+ "/" + storedName);
        //pj.setUrl("/api/pieces-jointes/" + storedName);
        pj.setTicket(ticket);
        PieceJointe saved = pieceJointeRepository.saveAndFlush(pj);
        //pieceJointeRepository.save(pj);
    }

}
