package com.univote.service;

import com.univote.model.Student;
import com.univote.repository.StudentRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

    public StudentService(StudentRepository studentRepository, PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Student register(Student s) {
        s.setPasswordHash(passwordEncoder.encode(s.getPasswordHash()));
        return studentRepository.save(s);
    }

    public Optional<Student> findByEmail(String email) { return studentRepository.findByEmail(email); }
    public Optional<Student> findByRegistrationNumber(String reg) { return studentRepository.findByRegistrationNumber(reg); }
    public Optional<Student> findById(Long id) { return studentRepository.findById(id); }
    public Student save(Student s) { return studentRepository.save(s); }

    public boolean checkPassword(Student s, String rawPassword) {
        return passwordEncoder.matches(rawPassword, s.getPasswordHash());
    }
}
