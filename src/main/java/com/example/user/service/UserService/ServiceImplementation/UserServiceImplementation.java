package com.example.user.service.UserService.ServiceImplementation;

import com.example.user.service.UserService.Globalexception.UserNotFoundException;
import com.example.user.service.UserService.Mapper.UserMapper;
import com.example.user.service.UserService.Repository.UserRepo;
import com.example.user.service.UserService.RequestDto.UserRequestdto;
import com.example.user.service.UserService.ResponseDto.RatingResponseDto;
import com.example.user.service.UserService.ResponseDto.UserResponsedto;
import com.example.user.service.UserService.Service.UserService;
import com.example.user.service.UserService.entities.User;
import com.example.user.service.UserService.external.external.services.RatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class UserServiceImplementation implements UserService {


    private final UserRepo userRepo;
    private final UserMapper userMapper;
    private final RestTemplate restTemplate;
    private final RatingService ratingService;

    @Override
    public UserResponsedto createUser(UserRequestdto userrequestdto) {

        User user = userMapper.toEntity(userrequestdto);

        userRepo.save(user);


        return userMapper.toDto(user);
    }

    @Override
    public List<UserResponsedto> GetUser()
    {
return userRepo.findAll()
        .stream().map(userMapper::toDto).toList();

    }

    @Override
    public UserResponsedto GetUserById(Long Id){
        User user= userRepo.findById(Id).orElseThrow(()->new UserNotFoundException("User Not Found"));
        return userMapper.toDto(user);
    }

//   @Override
//    public void deleteUser(Long Id){
//        User user=userRepo.deleteById(Id);
//        return "";
//   }


    @Override
    public UserResponsedto GetUserWithRating(Long Id){

        User user=userRepo.findById(Id).orElseThrow(()->new UserNotFoundException("User Not Found"));

RatingResponseDto rating=restTemplate.getForObject("http://RATING-SERVICE/Rating/get/"+Id, RatingResponseDto.class);

UserResponsedto userResponsedto=new UserResponsedto(
user.getUserName(),
        user.getPhoneNumber(),
        user.getEmail(),
        rating
);

return userResponsedto;
    }



    @Override
    public UserResponsedto getRating(Long Id) {
        User user=userRepo.findById(Id).orElseThrow(()->new UserNotFoundException("User Not Found"));

        RatingResponseDto rating=ratingService.getRating(Id);

        UserResponsedto userResponsedto = new UserResponsedto(
                user.getUserName(),
                user.getPhoneNumber(),
                user.getEmail(),
                rating
        );
        return userResponsedto;

    }
}
