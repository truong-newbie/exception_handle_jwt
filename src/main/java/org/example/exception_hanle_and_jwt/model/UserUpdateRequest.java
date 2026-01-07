package org.example.exception_hanle_and_jwt.model;

import lombok.Getter;

@Getter
public class UserUpdateRequest {
    private long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
}
