package com.example.demo11.controller;

import com.example.demo11.error.UserAlreadyExist;
import com.example.demo11.error.UserNotFoundException;
import com.example.demo11.base.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionalController {
    @ExceptionHandler( {UserNotFoundException.class,  UserAlreadyExist.class})
    public ApiResponse<?> handleError(Exception e){
        ApiResponse apiResponse = new ApiResponse<>();
        apiResponse.setHttpStatus(HttpStatus.NOT_FOUND);
        apiResponse.setSuccess(false);
        apiResponse.setData(e.getLocalizedMessage());
        return apiResponse;

    }
}
