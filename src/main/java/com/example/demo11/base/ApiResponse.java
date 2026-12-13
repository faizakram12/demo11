package com.example.demo11.base;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class ApiResponse<T>{
    private T data;
    private String errorMessage;
    private HttpStatus httpStatus;
    private boolean success;
}
