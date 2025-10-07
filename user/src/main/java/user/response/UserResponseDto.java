package user.response;

import lombok.Builder;

import java.util.UUID;

@Builder
public record UserResponseDto (
        UUID UserId,
        String name,
        String email
){
}
