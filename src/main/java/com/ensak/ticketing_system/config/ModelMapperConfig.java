package com.ensak.ticketing_system.config;

import com.ensak.ticketing_system.DTO.requests.ticket.TicketRequestDto;
import com.ensak.ticketing_system.DTO.responses.PieceJointe.PieceJointeResponseDTO;
import com.ensak.ticketing_system.DTO.responses.user.UserResponseDTO;
import com.ensak.ticketing_system.Entities.PieceJointe;
import com.ensak.ticketing_system.Entities.Ticket;
import com.ensak.ticketing_system.Entities.Users;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeMap;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.modelmapper.convention.MatchingStrategies;
@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {

        ModelMapper mapper = new ModelMapper();
        mapper.typeMap(PieceJointe.class, PieceJointeResponseDTO.class)
                .addMappings(m -> {
                    m.map(PieceJointe::getNomOriginal, PieceJointeResponseDTO::setNomOriginal);
                    m.map(PieceJointe::getUrl, PieceJointeResponseDTO::setUrl);
                    m.map(PieceJointe::getTypeFichier, PieceJointeResponseDTO::setTypeFichier);
                    m.map(PieceJointe::getTaille, PieceJointeResponseDTO::setTaille);
                });
        mapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT);

        TypeMap<TicketRequestDto, Ticket> typeMap =
                mapper.createTypeMap(TicketRequestDto.class, Ticket.class);

        typeMap.addMappings(m -> {

            // explicit mappings only
            m.map(TicketRequestDto::getSujet, Ticket::setSujet);
            m.map(TicketRequestDto::getDescription, Ticket::setDescription);
           // m.map(TicketRequestDto::getStatut, Ticket::setStatut);
            m.map(TicketRequestDto::getPriorite, Ticket::setPriorite);

            // ignore complex fields
            m.skip(Ticket::setTicketId);
            m.skip(Ticket::setDemandeur);
            m.skip(Ticket::setAgent);
            m.skip(Ticket::setOrganisation);
           // m.skip(Ticket::setPiecesJointes);
        });
        mapper.typeMap(Users.class, UserResponseDTO.class)
                .addMappings(m -> {
                    m.map(
                            src -> src.getOrganisation().getOrganisationId(),
                            UserResponseDTO::setOrganisationId
                    );
                });
        return mapper;
    }
}
