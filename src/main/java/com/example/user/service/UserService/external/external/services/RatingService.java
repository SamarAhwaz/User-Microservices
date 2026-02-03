package com.example.user.service.UserService.external.external.services;

import com.example.user.service.UserService.ResponseDto.RatingResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("RATINGSERVICE")
public interface RatingService {




    @GetMapping("/Rating/get/{Id}")
    RatingResponseDto getRating(@PathVariable("Id") Long Id);
}
