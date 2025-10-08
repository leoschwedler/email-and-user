package user.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import user.domain.User;
import user.mapper.UserMapper;
import user.request.UserRequestDto;
import user.response.UserResponseDto;
import user.service.UserService;

import java.util.HashMap;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("user/")
public class UserController {

    private final UserService service;

    @PostMapping(value = "/create")
    public ResponseEntity<HashMap<String, Object>> createUser(@Valid @RequestBody UserRequestDto request){
        User user = service.save(UserMapper.toEntity(request));
        HashMap<String, Object> response = new HashMap<>();
        response.put("Message", "User created");
        response.put("Data", UserMapper.toResponse(user));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<HashMap<String, Object>> findAllUsers() {
        List<User> users = service.findAll();
        HashMap<String, Object> response = new HashMap<>();
        response.put("Message", "Users retrieved successfully");
        response.put("Data", users);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}

