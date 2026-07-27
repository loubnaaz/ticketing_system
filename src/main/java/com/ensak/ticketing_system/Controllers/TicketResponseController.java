package com.ensak.ticketing_system.Controllers;

import com.ensak.ticketing_system.DTO.requests.ticket.TicketRequestDto;
import com.ensak.ticketing_system.DTO.requests.ticket.TicketResponseRequestDto;
import com.ensak.ticketing_system.DTO.responses.ticket.ResponseTicketDto;
import com.ensak.ticketing_system.DTO.responses.ticket.TicketResponseDto;
import com.ensak.ticketing_system.Services.PieceJointeService;
import com.ensak.ticketing_system.Services.TicketResponseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/ticket-responses")
@RequiredArgsConstructor
public class TicketResponseController {

    private final TicketResponseService ticketResponseService;
    private final PieceJointeService pieceJointeService;

  /*  @PreAuthorize("hasAnyRole('ADMIN', 'AGENT', 'DEMANDEUR')")
    @PostMapping(value = "/{ticketId}",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)


    public ResponseEntity<ResponseTicketDto> addResponse(

            @PathVariable Long ticketId,

            @RequestPart("response") TicketResponseRequestDto dto,

            @RequestPart(value = "files", required = false)
            List<MultipartFile> files

    ) throws IOException {

        return ResponseEntity.ok(
                ticketResponseService.addResponse(ticketId, dto, files)
        );
    }*/
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT', 'DEMANDEUR')")
    @PostMapping("/{ticketId}")
    public ResponseEntity<ResponseTicketDto> addResponse(
            @PathVariable Long ticketId,
            @RequestBody TicketResponseRequestDto dto) {

        ResponseTicketDto response = ticketResponseService.addResponse(ticketId, dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT', 'DEMANDEUR')")
    @PostMapping("/{responseId}/pieces-jointes")
    public ResponseEntity<Void> addPieceJointe(
            @PathVariable Long responseId,
            @RequestParam("file") MultipartFile file) throws IOException {

        pieceJointeService.addPieceJointeToResponse(responseId, file);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }



    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT', 'DEMANDEUR')")
    @GetMapping("/{ticketId}")
    public ResponseEntity<List<ResponseTicketDto>>
    getResponses(  @PathVariable Long ticketId) {

        return ResponseEntity.ok(

                ticketResponseService.getResponses(ticketId)

        );
    }
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT', 'DEMANDEUR')")
    @PostMapping("/{responseId}/attachments")
    public ResponseEntity<Void> uploadAttachment(

            @PathVariable Long responseId,

            @RequestParam("file")
            MultipartFile file) throws IOException {

        pieceJointeService.addPieceJointeToResponse(
                responseId,
                file);

        return ResponseEntity.ok().build();

    }

}