package user.producer;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import user.domain.User;
import user.dto.EmailDto;

@RequiredArgsConstructor
@Component
public class UserProducer {

    private final RabbitTemplate rabbitTemplate;

    public static final String ROUTING_KEY = "email-queue";

    public void sendUserCreatedEvent(User user){
        EmailDto emailDto = EmailDto.builder()
                .userId(user.getUserId())
                .emailTo(user.getEmail())
                .emailSubject("Welcome to Jaxa10x")
                .body("Ola chupeta: " + user.getName() + " novo email na caixa de SPAM!!!")
                .build();
        rabbitTemplate.convertAndSend(
                "",
                ROUTING_KEY,
                emailDto
        );
    }

}
