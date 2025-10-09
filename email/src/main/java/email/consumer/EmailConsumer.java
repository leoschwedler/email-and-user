package email.consumer;

import email.config.RabbitMq;
import email.domain.Email;
import email.dto.EmailDto;
import email.service.EmailService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class EmailConsumer {

    @Autowired
    private EmailService service;

    @RabbitListener(queues = RabbitMq.QUEUE_EMAIL)
    public void listenEmailQueue(@Payload EmailDto emailDto){
        Email email = Email.builder()
                .userId(emailDto.userId())
                .emailSubject(emailDto.emailSubject())
                .emailTo(emailDto.emailTo())
                .body(emailDto.body())
                .build();
        service.sendEmail(email);
    }
}
