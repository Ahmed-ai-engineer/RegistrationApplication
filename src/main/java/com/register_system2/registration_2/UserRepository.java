package com.register_system2.registration_2;

import org.springframework.boot.autoconfigure.security.SecurityProperties;

public interface UserRepository {
    void save(User user);
    User findByEmail(String email);
}

