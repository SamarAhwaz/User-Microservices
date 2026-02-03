package com.example.user.service.UserService.Controller;

import com.example.user.service.UserService.Mapper.UserMapper;
import com.example.user.service.UserService.RequestDto.UserRequestdto;
import com.example.user.service.UserService.ResponseDto.UserResponsedto;
import com.example.user.service.UserService.Service.UserService;
import com.example.user.service.UserService.entities.User;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("User")
public class UserController {

    Logger logger = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;
    private  final UserMapper mapper;


    @PostMapping("create")
    public UserResponsedto CreateUser(@RequestBody UserRequestdto userRequestdto){
        return userService.createUser(userRequestdto);
    }

    @GetMapping("get")
    public List<UserResponsedto> GetAllUsers(){
        return userService.GetUser();
    }

    @GetMapping("{Id}")
    public UserResponsedto getUserById(@PathVariable("Id")Long Id){
        return userService.GetUserById(Id);
    }

    @GetMapping("rat/{Id}")
    @CircuitBreaker(name="rating_Service",fallbackMethod = "RatingService")
    public ResponseEntity<UserResponsedto> GetUserWithRating(@PathVariable("Id") Long Id){

        UserResponsedto  userResponsedto= userService.GetUserWithRating(Id);
    return ResponseEntity.ok(userResponsedto);}

    public ResponseEntity<UserResponsedto> RatingService(Long Id, Exception ex){
        logger.info("Fallack is executed because of RatingService is down: ",ex.getMessage());
        User user=User.builder()
                .id(Id)
                .userName("Mustufa Pasha")
                .email("Mustufa@.com")
                .build();
        return new ResponseEntity<>(mapper.toDto(user), HttpStatus.OK);
    }

    @GetMapping("Get/{Id}")
    public UserResponsedto getUserByUserId(@PathVariable("Id") Long Id){
        return userService.getRating(Id);
    }
}


