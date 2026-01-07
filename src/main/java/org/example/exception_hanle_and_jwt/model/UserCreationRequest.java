package org.example.exception_hanle_and_jwt.model;

import lombok.Getter;

@Getter
public class UserCreationRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String phoneNumber;
}
