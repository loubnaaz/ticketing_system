package com.ensak.ticketing_system.Controllers;

import com.ensak.ticketing_system.DTO.requests.ticket.TicketRequestDto;
import com.ensak.ticketing_system.DTO.requests.ticket.UpdateTicketStatusDto;
import com.ensak.ticketing_system.DTO.responses.ticket.TicketResponseDto;
import com.ensak.ticketing_system.Services.PieceJointeService;
import com.ensak.ticketing_system.Services.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    @Autowired
    TicketService ticketService;
    @Autowired
    PieceJointeService pieceJointeService;


    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    @GetMapping("/all")
    ResponseEntity<List<TicketResponseDto>> getTickets() {
        // System.out.println("IN CONTROLLER ");
        List<TicketResponseDto> tickets = ticketService.getTicketList();
        //System.out.println("USER IN CONTEXT: " +   SecurityContextHolder.getContext().getAuthentication());
        return ResponseEntity.ok(tickets);
    }

    @PreAuthorize("hasRole('DEMANDEUR')")
    @GetMapping("/organisation-tickets")
    public ResponseEntity<List<TicketResponseDto>>
    getOrganisationTickets() {

        return ResponseEntity.ok(
                ticketService.getOrganisationTickets()
        );
    }
    @PreAuthorize("hasRole('DEMANDEUR')")
    @GetMapping("/mine")
    public ResponseEntity<List<TicketResponseDto>>
    getMyTickets() {

        return ResponseEntity.ok(
                ticketService.getMyTickets()
        );
    }
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT', 'DEMANDEUR')")
    @GetMapping("/{ticketId}")
    ResponseEntity<TicketResponseDto> getTicketId(@PathVariable Long ticketId) {

        TicketResponseDto  ticketResponseDto = ticketService.getTicketById(ticketId);
        return ResponseEntity.ok(ticketResponseDto);
    }

  /*  @PreAuthorize("hasAnyRole('ADMIN', 'AGENT', 'DEMANDEUR')")
    @PostMapping ("/add-ticket")
    public ResponseEntity<TicketResponseDto> addTicket(

            @RequestPart("ticket")
            TicketRequestDto request,

            @RequestPart(value = "files", required = false)
            List<MultipartFile> files

    ) throws IOException {

        TicketResponseDto ticket =
                ticketService.addTicket(request, files);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ticket);
    }
*/
  @PreAuthorize("hasAnyRole('ADMIN', 'AGENT', 'DEMANDEUR')")
  @PostMapping("/add-ticket")
  public ResponseEntity<TicketResponseDto> addTicket(
          @RequestBody TicketRequestDto request) {

      TicketResponseDto ticket = ticketService.addTicket(request);

      return ResponseEntity.status(HttpStatus.CREATED).body(ticket);
  }

    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT', 'DEMANDEUR')")
    @PostMapping("/{ticketId}/pieces-jointes")
    public ResponseEntity<Void> addPieceJointeToTicket(
            @PathVariable Long ticketId,
            @RequestParam("file") MultipartFile file
    ) throws IOException {

        pieceJointeService.addPieceJointeToTicket(ticketId, file);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT', 'DEMANDEUR')")
    @PutMapping("/update-ticket/{ticketId}")
    ResponseEntity<Void> UpdateTicket(@PathVariable Long ticketId ,@RequestBody UpdateTicketStatusDto updateTicketStatusDto ) {
        ticketService.updateTicket(ticketId, updateTicketStatusDto);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT', 'DEMANDEUR')")
    @DeleteMapping("/{ticketId}")
    ResponseEntity<Void> deleteTicketById (@PathVariable  Long ticketId) {
        ticketService.deleteTicketById(ticketId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

   /* @PreAuthorize("hasAnyRole('ADMIN', 'AGENT', 'DEMANDEUR')")
    @PostMapping("/{ticketId}/pieces-jointes")
    public ResponseEntity<Void> addPieceJointe(
            @PathVariable Long ticketId,
            @RequestParam("file") MultipartFile file) throws IOException {

        ticketService.addPieceJointe(ticketId, file);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }*/
}

  /*  @GetMapping("/all")
       public List<TicketDTO> getTickets(){

       return ticketService.getTicketList();
       }*/
  /*  @GetMapping("/{ticketId}")
    public TicketDTO getTicketId(@PathVariable Long ticketId) {

        return ticketService.getTicketById(ticketId);
    }
*/
   /* @PutMapping("/update-ticket/{ticketId}")
    public TicketDTO UpdateTicket(@PathVariable Long ticketId , @RequestBody TicketDTO ticketDto){
        return ticketService.updateTicket(ticketId, ticketDto);
    }*/

  /*  @DeleteMapping("/{ticketId}")
    public void delete(@PathVariable Long ticketId) {
        ticketService.deleteTicketById(ticketId);
    }*/
