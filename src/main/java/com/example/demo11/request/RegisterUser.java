package com.example.demo11.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class RegisterUser {
    private String userName;
    private String mobileNumber;
    private String userEmail;
    private String password;


}
