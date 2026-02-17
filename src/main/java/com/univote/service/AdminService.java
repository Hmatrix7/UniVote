package com.univote.service;

import com.univote.model.Admin;
import com.univote.repository.AdminRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminService {
    private final AdminRepository repo;
    private final PasswordEncoder encoder;

    public AdminService(AdminRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public Optional<Admin> findByUsername(String username) { return repo.findByUsername(username); }

    public Admin createIfNotExist(String username, String rawPassword) {
        return repo.findByUsername(username).orElseGet(() -> {
            Admin a = new Admin();
            a.setUsername(username);
            a.setPasswordHash(encoder.encode(rawPassword));
            return repo.save(a);
        });
    }
}
