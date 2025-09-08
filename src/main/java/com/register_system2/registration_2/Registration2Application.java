package com.register_system2.registration_2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Registration2Application {
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(Registration2Application.class, args);
        var userService = context.getBean(UserService.class);
        userService.registerUser(new User(1L,"anas65@gmail.com","AnasDaugh","Anas"));

    }

}

