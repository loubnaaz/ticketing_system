package com.ensak.ticketing_system.Services;

import com.ensak.ticketing_system.DTO.requests.ticket.TicketResponseRequestDto;
import com.ensak.ticketing_system.DTO.responses.PieceJointe.PieceJointeResponseDTO;
import com.ensak.ticketing_system.DTO.responses.ticket.ResponseTicketDto;
import com.ensak.ticketing_system.Entities.PieceJointe;
import com.ensak.ticketing_system.Entities.Ticket;
import com.ensak.ticketing_system.Entities.TicketResponse;
import com.ensak.ticketing_system.Entities.Users;
import com.ensak.ticketing_system.Repositories.PieceJointeRepository;
import com.ensak.ticketing_system.Repositories.TicketRepository;
import com.ensak.ticketing_system.Repositories.TicketResponseRepository;
import com.ensak.ticketing_system.Repositories.UserRepository;
import com.ensak.ticketing_system.Services.Interfaces.ITicketResponseService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class TicketResponseService implements ITicketResponseService {

        private final TicketRepository ticketRepository;
        private final NotificationService notificationService;
        private final TicketResponseRepository responseRepository;
        private final UserRepository usersRepository;
        private final PieceJointeRepository pieceJointeRepository;
        private final ModelMapper mapper;
    private final PieceJointeService pieceJointeService;
    @Override
    public List<ResponseTicketDto> getResponses(Long ticketId) {

        return responseRepository
                .findByTicketTicketIdOrderByCreatedAtAsc(ticketId)
                .stream()
                .map(this::mapToDto)
                .toList();
    }
        @Override
        public ResponseTicketDto addResponse(
                Long ticketId,
                TicketResponseRequestDto dto )  {

            Authentication auth = SecurityContextHolder
                    .getContext()
                    .getAuthentication();

            String email = auth.getName();

            Users sender = usersRepository.findByEmail(email)
                    .orElseThrow(() ->
                            new RuntimeException("User not found"));

            Ticket ticket = ticketRepository.findById(ticketId)
                    .orElseThrow(() ->
                            new RuntimeException("Ticket not found"));

            TicketResponse response = new TicketResponse();

            response.setMessage(dto.getMessage());

            response.setTicket(ticket);

            response.setSender(sender);

            TicketResponse saved =
                    responseRepository.save(response);

            // Add attachments
         /*   if (files != null && !files.isEmpty()) {

                for (MultipartFile file : files) {

                    pieceJointeService.addPieceJointeToResponse(
                            saved.getResponseId(),
                            file
                    );
                }
            }*/

            notificationService.notifyNewResponse(saved);

            // Reload response to get attachments
            saved = responseRepository.findById(saved.getResponseId())
                    .orElseThrow(() ->
                            new RuntimeException("Response not found"));

            return mapToDto(saved);
        }



    private ResponseTicketDto mapToDto(TicketResponse response) {

        ResponseTicketDto dto =
                mapper.map(response, ResponseTicketDto.class);

        dto.setSenderId(response.getSender().getId());

        dto.setSenderNom(
                response.getSender().getFirstName() + " " +
                        response.getSender().getLastName()
        );

        List<PieceJointeResponseDTO> pieces = new ArrayList<>();

        if (response.getPiecesJointes() != null) {

            pieces = response.getPiecesJointes()
                    .stream()
                    .map(piece -> {
                        PieceJointeResponseDTO pjDto = new PieceJointeResponseDTO();
                        pjDto.setNomOriginal(piece.getNomOriginal());
                        pjDto.setNomOriginal(piece.getNomOriginal());
                        pjDto.setUrl(piece.getUrl());
                        pjDto.setTypeFichier(piece.getTypeFichier());
                        pjDto.setTaille(piece.getTaille());
                        pjDto.setNomStocke(piece.getNomStocke());

                        return pjDto;
                    })
                    .toList();
        }

        dto.setPiecesJointes(pieces);

        return dto;
    }


}
