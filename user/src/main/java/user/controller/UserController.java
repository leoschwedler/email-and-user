package user.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import user.domain.User;
import user.mapper.UserMapper;
import user.request.UserRequestDto;
import user.response.UserResponseDto;
import user.service.UserService;

import java.util.HashMap;

@RestController
@RequiredArgsConstructor
@RequestMapping("user/")
public class UserController {

    private final UserService service;

    @PostMapping(value = "/create")
    public ResponseEntity<HashMap<String, Object>> createUser(@Valid @RequestBody UserRequestDto request){
        User user = service.createUser(UserMapper.toEntity(request));
        HashMap<String, Object> response = new HashMap<>();
        response.put("Message", "User created");
        response.put("Data", UserMapper.toResponse(user));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
