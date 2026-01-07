package org.example.exception_hanle_and_jwt.service;

import org.example.exception_hanle_and_jwt.model.User;
import org.example.exception_hanle_and_jwt.model.UserCreationRequest;
import org.example.exception_hanle_and_jwt.model.UserUpdateRequest;

import java.util.List;

public interface UserService {
     long save(UserCreationRequest req);
    List<User> findAll();
    long update(UserUpdateRequest req);
    long delete(long id);
}
