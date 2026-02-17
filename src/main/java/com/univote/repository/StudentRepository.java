package com.univote.repository;

import com.univote.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByRegistrationNumber(String reg);
    Optional<Student> findByEmail(String email);
    Optional<Student> findByPhoneNumber(String phone);
}
