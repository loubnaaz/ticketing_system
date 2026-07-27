package com.ensak.ticketing_system.Services.Interfaces;

import com.ensak.ticketing_system.Entities.Ticket;
import com.ensak.ticketing_system.Entities.TicketResponse;
import com.ensak.ticketing_system.Entities.Users;

import java.time.Duration;

public interface INotificationService {

    void notifyTicketCreated(Ticket ticket);

    void notifyTicketCreated (Users user, String title, String message, Long ticketId);

     void notifyTicketAssigned(Ticket ticket);

    void notifyNewResponse(TicketResponse response);

    void notifyTicketClosed(Ticket ticket);
    String generateTemporaryPassword();
    void initializeVerification(Users user, Duration expiration);
    void sendVerificationEmail (Users user);
    void sendWelcomeEmail( Users user, String temporaryPassword );

}