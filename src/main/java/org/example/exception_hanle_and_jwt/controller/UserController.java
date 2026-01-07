package org.example.exception_hanle_and_jwt.controller;

import lombok.RequiredArgsConstructor;
import org.example.exception_hanle_and_jwt.model.User;
import org.example.exception_hanle_and_jwt.model.UserCreationRequest;
import org.example.exception_hanle_and_jwt.model.UserUpdateRequest;
import org.example.exception_hanle_and_jwt.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/add")
    public ResponseEntity<Object> createUser(@RequestBody UserCreationRequest req){
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("status", HttpStatus.CREATED.value());
        result.put("message", "user created successfully ");
        result.put("data", userService.save(req));
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }


    @GetMapping("/users")
    public Map<String, Object> getUsers(){
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("status", HttpStatus.OK.value());
        result.put("message", "user list");
        result.put("data", userService.findAll());
        return result;
    }

    @PatchMapping("/update")
    public Map<String,Object> updateUser(@RequestBody UserUpdateRequest req){
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("status", HttpStatus.OK.value());
        result.put("message", "update user success");
        result.put("data", userService.update(req));
        return result;
    }

    @DeleteMapping("/delete/{id}")
    public Map<String, Object> deleteUser(@PathVariable long id) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("status", HttpStatus.OK.value());
        result.put("message", "Delete user success");
        result.put("data", userService.delete(id));
        return result;
    }

}
