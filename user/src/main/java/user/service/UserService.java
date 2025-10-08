package user.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import user.domain.User;
import user.mapper.UserMapper;
import user.producer.UserProducer;
import user.repository.UserRepository;
import user.response.UserResponseDto;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;
    private final UserProducer producer;

    @Transactional
    public User save(User userEntity){
        userEntity = repository.save(userEntity);
      producer.sendUserCreatedEvent(userEntity);
      return userEntity;
    }


    public List<User> findAll() {
        return repository.findAll();
    }


}
