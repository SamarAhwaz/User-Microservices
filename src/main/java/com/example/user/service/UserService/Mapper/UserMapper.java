package com.example.user.service.UserService.Mapper;

import com.example.user.service.UserService.RequestDto.UserRequestdto;
import com.example.user.service.UserService.ResponseDto.UserResponsedto;
import com.example.user.service.UserService.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel="spring")
public interface UserMapper {

    UserResponsedto toDto(User user);
    User toEntity(UserRequestdto userRequestdto);
}
