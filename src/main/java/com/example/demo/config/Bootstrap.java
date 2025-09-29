package com.example.demo.config;

import com.example.demo.domain.UserAccount;
import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class Bootstrap {
    @Bean
    CommandLineRunner init(UserRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.findByUsername("admin").isEmpty()) {
                UserAccount u = new UserAccount();
                u.setUsername("admin");
                u.setPassword(encoder.encode("password123"));
                u.setFullName("Admin User");
                u.setEmail("admin@example.com");
                u.setRoles("ROLE_ADMIN,ROLE_USER");
                repo.save(u);
            }
            if (repo.findByUsername("user").isEmpty()) {
                UserAccount u = new UserAccount();
                u.setUsername("user");
                u.setPassword(encoder.encode("password123"));
                u.setFullName("Normal User");
                u.setEmail("user@example.com");
                u.setRoles("ROLE_USER");
                repo.save(u);
            }
        };
    }
}
