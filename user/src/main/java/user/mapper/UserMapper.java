package user.mapper;

import lombok.experimental.UtilityClass;
import user.domain.User;
import user.request.UserRequestDto;
import user.response.UserResponseDto;

@UtilityClass
public class UserMapper {

   public User toEntity(UserRequestDto request){
       return User.builder()
               .name(request.name())
               .email(request.email())
               .build();
   }

   public UserResponseDto toResponse(User user){
       return UserResponseDto.builder()
               .UserId(user.getUserId())
               .name(user.getName())
               .email(user.getEmail())
               .build();
   }
}
