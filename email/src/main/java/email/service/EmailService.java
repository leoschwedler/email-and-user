package email.service;

import email.domain.Email;
import email.enums.EmailStatus;
import email.repository.EmailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    private final EmailRepository repository;



    private String emailfrom;

    public void sendEmail(Email email) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("leonardoschwedler@gmail.com");
            message.setTo(email.getEmailTo());
            message.setSubject(email.getEmailSubject());
            message.setText(email.getBody());

            mailSender.send(message);
            email.setStatusEmail(EmailStatus.SENT);
            email.setSendDateEmail(LocalDateTime.now());
        } catch (MailException e) {
            email.setStatusEmail(EmailStatus.FAILED);
            System.out.println("Error sending email: " + e.getMessage());
        } finally {
            repository.save(email);
        }
    }
}
