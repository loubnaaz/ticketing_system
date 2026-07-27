package com.ensak.ticketing_system.Services.Interfaces;

import com.ensak.ticketing_system.DTO.requests.ticket.TicketResponseRequestDto;
import com.ensak.ticketing_system.DTO.responses.ticket.ResponseTicketDto;
import com.ensak.ticketing_system.DTO.responses.ticket.TicketResponseDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface  ITicketResponseService {

    ResponseTicketDto addResponse(
            Long ticketId,
            TicketResponseRequestDto dto ) ;

    List<ResponseTicketDto> getResponses(Long ticketId);

    //void addPieceJointe(Long responseId, MultipartFile file) throws IOException;
}
