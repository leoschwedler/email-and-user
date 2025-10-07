package user.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import user.domain.User;
import user.mapper.UserMapper;
import user.repository.UserRepository;
import user.response.UserResponseDto;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    @Transactional
    public User createUser(User user){
       User userSaved = repository.save(user);
       return userSaved;
    }
}
