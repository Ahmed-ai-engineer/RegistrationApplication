package com.register_system2.registration_2;

import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.stereotype.Repository;

import java.util.HashMap;

@Repository
public class InMemoryUserRepository implements UserRepository {
    private HashMap<String,User> userDetails = new HashMap<>();
    @Override
    public void save(User user) {
        System.out.println("Saving User:" + user);
        userDetails.put(user.getEmail(),user);

    }

    @Override
    public User findByEmail(String email) {
        return userDetails.getOrDefault(email,null);
    }
}
