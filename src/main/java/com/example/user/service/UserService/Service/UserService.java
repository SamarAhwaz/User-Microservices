package com.example.user.service.UserService.Service;

import com.example.user.service.UserService.RequestDto.UserRequestdto;
import com.example.user.service.UserService.ResponseDto.UserResponsedto;

import java.util.List;

public interface UserService {

    UserResponsedto createUser(UserRequestdto userrequestdto);
    List<UserResponsedto> GetUser();
    UserResponsedto GetUserById(Long Id);
//    UserResponsedto updateUser(Long Id);
//    void deleteUser(Long Id);

    UserResponsedto GetUserWithRating(Long Id);
    UserResponsedto getRating(Long Id);
}
