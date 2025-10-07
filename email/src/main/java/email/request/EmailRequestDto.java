package email.request;

import java.util.UUID;

public record EmailRequestDto (
        UUID id,
        String subject,
        String body
){
}
