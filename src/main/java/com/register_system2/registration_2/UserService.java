package com.register_system2.registration_2;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    private UserRepository userRepository;
    private NotificationService notificationService;

    public UserService(NotificationService notificationService, UserRepository userRepository) {
        this.notificationService = notificationService;
        this.userRepository = userRepository;
    }

    public void registerUser(User user) {
        if (userRepository.findByEmail(user.getEmail()) != null) {
            throw new IllegalArgumentException("User with Email adress: "+user.getEmail()+" already in use");
        }
        userRepository.save(user);
        notificationService.send("You have successfully registered", user.getEmail());
    }

}

