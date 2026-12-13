
package com.quickq.service;

import com.quickq.entity.User;
import com.quickq.entity.QueueToken;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger log =
            LoggerFactory.getLogger(EmailService.class);

    private final JavaMailSender mailSender;

    @Value("${quickq.admin-email}")
    private String adminEmail;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendBookingEmails(User user, QueueToken token) {

        String customerMessage =
                "Hello " + user.getName() + ",\n\n" +
                        "Your QuickQ token has been booked successfully.\n\n" +
                        "Token Number: " + token.getTokenNumber() + "\n" +
                        "Thank you for using QuickQ.";

        sendEmail(
                user.getEmail(),
                "QuickQ - Booking Confirmation",
                customerMessage
        );

        String adminMessage =
                "A new QuickQ token has been booked.\n\n" +
                        "Customer: " + user.getName() + "\n" +
                        "Email: " + user.getEmail() + "\n" +
                        "Token: " + token.getTokenNumber();

        sendEmail(
                adminEmail,
                "QuickQ - New Booking",
                adminMessage
        );
    }

    private void sendEmail(String recipient, String subject, String body) {

        try {
            SimpleMailMessage message = new SimpleMailMessage();

            message.setTo(recipient);
            message.setSubject(subject);
            message.setText(body);

            mailSender.send(message);

            log.info("QuickQ email successfully sent to {}", recipient);

        } catch (Exception e) {
            log.error("QuickQ email failed for {}: {}",
                    recipient, e.getMessage(), e);
        }
    }
}
