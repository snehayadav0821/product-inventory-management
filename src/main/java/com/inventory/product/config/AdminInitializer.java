
package com.inventory.product.config;

import com.inventory.product.entity.AppUser;
import com.inventory.product.entity.Role;
import com.inventory.product.repository.UserRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

@Component
public class AdminInitializer
        implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final String adminPassword;

    public AdminInitializer(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            @Value("${app.admin.password}")
            String adminPassword) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.adminPassword = adminPassword;
    }

    @Override
    public void run(String... args) {

        if (!userRepository.existsByUsername("admin")) {

            if (adminPassword.length() < 12
                    || adminPassword.getBytes(
                    StandardCharsets.UTF_8
            ).length > 72) {

                throw new IllegalStateException(
                        "Configure a valid ADMIN_PASSWORD"
                );
            }

            AppUser admin = new AppUser(
                    "admin",
                    passwordEncoder.encode(adminPassword),
                    Role.ADMIN
            );

            userRepository.save(admin);

            System.out.println(
                    "Administrator account created"
            );
        }
    }
}
