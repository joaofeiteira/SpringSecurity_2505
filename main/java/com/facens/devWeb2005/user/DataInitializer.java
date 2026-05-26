package com.facens.devWeb2005.user;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository repo;
    private final PasswordEncoder encoder;

    public DataInitializer(UserRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {
        if (!repo.existsByUsername("admin")) {
            repo.save(new AppUser("admin", encoder.encode("admin123"), Role.ADMIN));
        }
        if (!repo.existsByUsername("user")) {
            repo.save(new AppUser("user", encoder.encode("user123"), Role.USER));
        }
    }
}
