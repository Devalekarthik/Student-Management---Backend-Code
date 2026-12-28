
package com.karthikPratice.studentManagement.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.karthikPratice.studentManagement.model.Users;
import com.karthikPratice.studentManagement.repository.UsersRepository;

@Configuration
public class DataIntializer {

    @Bean
    CommandLineRunner loadSampleData(UsersRepository usersRepository, PasswordEncoder passwordEncoder) {
        return args -> {

            if (!usersRepository.existsByUserName("Karthik")) {
                Users users = new Users();
                users.setUserName("Karthik");
                users.setPassword(passwordEncoder.encode("Karthik@123"));
                users.setActive(true);
                users.setRole("ROLE_ADMIN");

                usersRepository.save(users);
            }
        };
    }
}
