package org.example.exception_hanle_and_jwt.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.exception_hanle_and_jwt.exception.ResourceNotFoundException;
import org.example.exception_hanle_and_jwt.model.User;
import org.example.exception_hanle_and_jwt.model.UserCreationRequest;
import org.example.exception_hanle_and_jwt.model.UserUpdateRequest;
import org.example.exception_hanle_and_jwt.repository.UserRepository;
import org.example.exception_hanle_and_jwt.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public long save(UserCreationRequest req) {
        User user = new User();
        user.setLastName(req.getLastName());
        user.setFirstName(req.getFirstName());
        user.setEmail(req.getEmail());
        user.setPhoneNumber(req.getPhoneNumber());
        user.setPassword(req.getPassword());
        return userRepository.save(user).getId();
    }

    @Override
    public List<User> findAll() {
        return this.userRepository.findAll();
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public long update(UserUpdateRequest req) {
        User user= this.userRepository.findById(req.getId()).orElseThrow(()->  new ResourceNotFoundException("user not found"));
        user.setEmail(req.getEmail());
        user.setFirstName(req.getFirstName());
        user.setLastName(req.getLastName());
        user.setPhoneNumber(req.getPhoneNumber());
        this.userRepository.save(user);
        return 1;
    }

    @Override
    public long delete(long id) {
        this.userRepository.deleteById(id);
        return 1;
    }
}
