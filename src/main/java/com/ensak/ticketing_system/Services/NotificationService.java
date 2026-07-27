package com.ensak.ticketing_system.Services;

import com.ensak.ticketing_system.Entities.Notification;
import com.ensak.ticketing_system.Entities.Ticket;
import com.ensak.ticketing_system.Entities.TicketResponse;
import com.ensak.ticketing_system.Entities.Users;
import com.ensak.ticketing_system.Repositories.NotificationRepository;
import com.ensak.ticketing_system.Services.Interfaces.INotificationService;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NotificationService implements INotificationService {
    private final NotificationRepository notifRepository;
    private final EmailService emailService;



    @Override
    public void notifyTicketCreated(Users user, String title, String message, Long ticketId) {

        Notification notification = new Notification();

        notification.setUser(user);

        notification.setTitle(title);

        notification.setMessage(message);

        notification.setTicketId(ticketId);

        notifRepository.save(notification);

    }

    private void createNotification( Users user, String title, String message, Long ticketId) {

        Notification notification = new Notification();

        notification.setUser(user);

        notification.setTitle(title);

        notification.setMessage(message);

        notification.setTicketId(ticketId);

        notifRepository.save(notification);

        try {

            emailService.sendEmail(
                    user.getEmail(),
                    title,
                    message
            );
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
    @Override
    public void notifyTicketCreated(Ticket ticket) {

        createNotification(

                ticket.getDemandeur(),

                "Ticket créé",

                "Votre ticket \""
                        + ticket.getSujet()
                        + "\" a été créé avec succès.",

                ticket.getTicketId()

        );

        if (ticket.getAgent() != null) {

            createNotification(

                    ticket.getAgent(),

                    "Nouveau ticket",

                    "Le ticket \""
                            + ticket.getSujet()
                            + "\" vous a été attribué.",

                    ticket.getTicketId()

            );

        }

    }
    @Override
    public void notifyTicketAssigned(Ticket ticket) {

        if (ticket.getAgent() == null) {
            return;
        }
        createNotification(
                ticket.getAgent(),
                "Ticket attribué",
                "Le ticket \""
                        + ticket.getSujet()
                        + "\" vous a été attribué.",
                ticket.getTicketId()
        );
    }

    @Override
    public void notifyNewResponse(TicketResponse response) {
        System.out.println("===== NEW RESPONSE NOTIFICATION =====");
        Ticket ticket = response.getTicket();
        Users sender = response.getSender();

        System.out.println("Sender: " + sender.getEmail());

        System.out.println("Demandeur: " + ticket.getDemandeur().getEmail());

        if (sender.getId()
                .equals(ticket.getDemandeur().getId())) {
            createNotification(

                    ticket.getDemandeur(),

                    "reponse bien transmise ",

                    "Votre reponse  a été transmis avec succès.",

                    ticket.getTicketId()

            );


            if (ticket.getAgent() != null) {
                System.out.println("Agent: " + ticket.getAgent().getEmail());
                createNotification(

                        ticket.getAgent(),

                        "Nouvelle réponse",

                        "Le demandeur a répondu au ticket \""
                                + ticket.getSujet()
                                + "\".",

                        ticket.getTicketId()
                );
            }
        }
        else {
            createNotification(
                    ticket.getDemandeur(),
                    "Nouvelle réponse",
                    "L'agent a répondu à votre ticket \""
                            + ticket.getSujet()
                            + "\".",
                    ticket.getTicketId()
            );
        }
    }

    @Override
    public void notifyTicketClosed(Ticket ticket) {

        createNotification(

                ticket.getDemandeur(),

                "Ticket résolu",

                "Votre ticket \""
                        + ticket.getSujet()
                        + "\" a été clôturé.",

                ticket.getTicketId()

        );

    }

    @Override
    public void initializeVerification(Users user, Duration expiration) {

        user.setVerificationCode(generateVerificationCode());

        user.setVerificationCodeExpiresAt(
                LocalDateTime.now().plus(expiration)
        );

        user.setEnabled(false);
    }
    @Override
    public void sendVerificationEmail (Users user) {
        String subject = "Account Verification";
        String verificationCode = "VERIFICATION CODE " + user.getVerificationCode();

        String htmlMessage = "<html>"
                + "<body style=\"font-family: Arial, sans-serif;\">"
                + "<div style=\"background-color: #f5f5f5; padding: 20px;\">"
                + "<h2 style=\"color: #333;\">Welcome to our app!</h2>"
                + "<p style=\"font-size: 16px;\">Please enter the verification code below to continue:</p>"
                + "<div style=\"background-color: #fff; padding: 20px; border-radius: 5px; box-shadow: 0 0 10px rgba(0,0,0,0.1);\">"
                + "<h3 style=\"color: #333;\">Verification Code:</h3>"
                + "<p style=\"font-size: 18px; font-weight: bold; color: #007bff;\">" + verificationCode + "</p>"
                + "</div>"
                + "</div>"
                + "</body>"
                + "</html>";

        try {
            emailService.sendEmail(user.getEmail(), subject, htmlMessage);
        } catch (MessagingException e) {
            // Handle email sending exception
            e.printStackTrace();
        }
    }

    private String generateVerificationCode() {

        Random random = new Random();

        return String.valueOf(
                random.nextInt(900000) + 100000
        );
    }
    @Override
    public String generateTemporaryPassword() {

        return UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 10);
    }
    @Override
    public void sendWelcomeEmail(Users user, String temporaryPassword) {

        String subject = "Welcome to Smart Ticket";

        String htmlMessage =
                "<html>"
                        + "<body style='font-family: Arial, sans-serif; background-color:#f5f5f5; padding:20px;'>"
                        + "<div style='max-width:600px; margin:auto; background:white; padding:30px; border-radius:10px;'>"

                        + "<h2 style='color:#00877c;'>Welcome to Smart Ticket!</h2>"

                        + "<p>Your account has been successfully created by an administrator.</p>"

                        + "<p>You can now log in using the following credentials:</p>"

                        + "<table style='border-collapse:collapse;'>"
                        + "<tr>"
                        + "<td style='padding:8px;'><strong>Email:</strong></td>"
                        + "<td style='padding:8px;'>" + user.getEmail() + "</td>"
                        + "</tr>"

                        + "<tr>"
                        + "<td style='padding:8px;'><strong>Password:</strong></td>"
                        + "<td style='padding:8px;'>" + temporaryPassword + "</td>"
                        + "</tr>"
                        + "</table>"

                        + "<br>"

                        + "<p style='color:gray;font-size:12px;'>This email was generated automatically. Please do not reply.</p>"

                        + "</div>"
                        + "</body>"
                        + "</html>";

        try {

            emailService.sendEmail(
                    user.getEmail(),
                    subject,
                    htmlMessage
            );

        } catch (MessagingException e) {

            throw new RuntimeException("Unable to send welcome email.", e);

        }
    }
}
