package com.example.demo11.controller;

import com.example.demo11.error.UserAlreadyExist;
import com.example.demo11.model.User;
import com.example.demo11.request.LoginUser;
import com.example.demo11.request.RegisterUser;
import com.example.demo11.base.ApiResponse;
import com.example.demo11.response.LoginResponse;
import com.example.demo11.response.UserResponse;
import com.example.demo11.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/add")
    public UserResponse addUser (@RequestBody RegisterUser user) throws UserAlreadyExist {
        return userService.addUser(user);
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> loginUser(@RequestBody LoginUser loginUser){
        ApiResponse apiResponse = new ApiResponse<>();
        apiResponse.setData(userService.LoginUser(loginUser));
        apiResponse.setHttpStatus(HttpStatus.OK);
        apiResponse.setSuccess(true);
        return apiResponse;
    }

    @GetMapping("/getAllUser")
    public ApiResponse<List<User>> getAllUser(){
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setData(userService.getAllUser());
        apiResponse.setHttpStatus(HttpStatus.OK);
        apiResponse.setSuccess(true);
        return apiResponse;
    }

    @GetMapping("/getUser/{id}")
    public User getUser(@PathVariable String id){
        return userService.getUser(id);
    }

    @PutMapping("/updateUser")
    public User updateUser(@RequestBody User user){
        return userService.updateUser(user);
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse<Boolean> deleteUser(@PathVariable String id){
        ApiResponse apiResponse = new ApiResponse<>();
        apiResponse.setData(userService.deleteById(id));
        apiResponse.setHttpStatus(HttpStatus.OK);
        apiResponse.setSuccess(true);
        apiResponse.setErrorMessage("user Deleted");
        return apiResponse;
    }
}
