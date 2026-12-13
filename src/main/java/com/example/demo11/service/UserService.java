package com.example.demo11.service;

import com.example.demo11.error.UserAlreadyExist;
import com.example.demo11.model.Role;
import com.example.demo11.model.User;
import com.example.demo11.repository.UserRepository;
import com.example.demo11.request.LoginUser;
import com.example.demo11.request.RegisterUser;
import com.example.demo11.response.LoginResponse;
import com.example.demo11.response.UserResponse;
import com.example.demo11.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;



    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;


    UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }
    public UserResponse addUser(RegisterUser registerUser) throws UserAlreadyExist {

        User userInDb = userRepository.findByUserEmail(registerUser.getUserEmail());

        if (userInDb != null){
            throw new UserAlreadyExist("Email is already registered. please Login");
        }

        User user = new User();


        user.setPassword(passwordEncoder.encode(registerUser.getPassword()));
        user.setUserEmail(registerUser.getUserEmail());
        user.setUserName(registerUser.getUserName());
        user.setMobileNumber(registerUser.getMobileNumber());

        user.setRole(Role.USER);
        user.setEnabled(true);

//
        User savedUser = userRepository.save(user);
        UserResponse userResponse = new UserResponse();

        userResponse.setUserName(savedUser.getUserName());
        userResponse.setUserEmail(savedUser.getUserEmail());
        userResponse.setMobileNumber(savedUser.getMobileNumber());

        return userResponse ;


    }

    public User getUser(String id){
        return userRepository.findById(id).get();
    }

    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    public User updateUser(User user) {
        //s1 - if banner has id or not
        if (user.getUserId() == null) {
            return new User();
        }


        Optional<User> userInDb = userRepository.findById(user.getUserId());
        if (userInDb.isPresent()) {
            return userRepository.save(user);
        } else {
            return new User();
        }
    }

    public boolean deleteById(String id) {
        if(userRepository.existsById(id)){
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public LoginResponse LoginUser(LoginUser loginUser) {
        Authentication authentication1 = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginUser.getUserEmail(), loginUser.getPassword()));

        UserDetails userDetails = (UserDetails) authentication1.getPrincipal();

        String token = jwtService.generateToken(userDetails);

        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setType("Bearer");
        loginResponse.setToken(token);
        loginResponse.setExpiresIn(jwtService.getExpirationInSecond());

        return loginResponse;

    }
}
