package com.omni.www.omnidelivery.services;

import com.omni.www.omnidelivery.models.User;
import com.omni.www.omnidelivery.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User createUser(User user) {
        return userRepository.save(user);
    }
    public User getUserById(UUID id)
    {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not Found by Id " + id));
    }
    public List<User> getAllUser()
    {
        return userRepository.findAll();
    }
}