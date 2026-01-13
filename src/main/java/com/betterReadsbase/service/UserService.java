package com.betterReadsbase.service;

import com.betterReadsbase.entity.User;
import com.betterReadsbase.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<User>getAllUsers(){
        log.info("Fetching all users from the database");
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        log.debug("Fetching user by id: {}", id);
        return userRepository.findById(id).orElse(null);
    }

    public User createUser(User user) {
        log.info("Creating new user: {}", user.getUsername());
        return userRepository.save(user);
    }

    public User updateUser(Long id , User updatedUser) {
        log.info("Updating user with id: {}", id);
        return userRepository.findById(id).map(user -> {
            user.setUsername(updatedUser.getUsername());
            user.setEmail(updatedUser.getEmail());
            return userRepository.save(user);
        }).orElse(null);
    }

    public void deleteUser(Long id) {
        log.warn("Deleting user with id: {}", id);
        userRepository.deleteById(id);
    }


}
