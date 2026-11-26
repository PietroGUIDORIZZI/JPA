package com.pietro.shopping.config;

import com.pietro.shopping.entities.User;
import com.pietro.shopping.repositories.UserRepository;
import com.pietro.shopping.services.UserService;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.Arrays;

@Configuration()
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired
    private UserRepository  userRepository;
    private UserService service;

    @Override
    public void run(String ... args) throws Exception {
        User u1 = new User(null, "Maria Brown", "maria@gmail.com", "988888888", "123456");
        User u2 = new User(null, "Alex Green", "alex@gmail.com",
                           "977777777", "123456");

        userRepository.saveAll(Arrays.asList(u1, u2));


    }
}


