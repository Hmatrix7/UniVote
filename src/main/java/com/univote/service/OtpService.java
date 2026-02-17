package com.univote.service;

import com.univote.model.OtpCode;
import com.univote.model.Student;
import com.univote.repository.OtpCodeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class OtpService {
    private final OtpCodeRepository repo;
    private final SmsService smsService;
    private final long expirationSeconds;

    public OtpService(OtpCodeRepository repo, SmsService smsService, @Value("${univote.otp.expirationSeconds}") long expirationSeconds) {
        this.repo = repo;
        this.smsService = smsService;
        this.expirationSeconds = expirationSeconds;
    }

    public OtpCode generateOtpFor(Student student) {
        String code = String.format("%06d", new Random().nextInt(1_000_000));
        OtpCode otp = new OtpCode();
        otp.setStudent(student);
        otp.setCode(code);
        otp.setExpiresAt(LocalDateTime.now().plusSeconds(expirationSeconds));
        otp.setUsed(false);
        OtpCode saved = repo.save(otp);
        smsService.sendOtp(student.getPhoneNumber(), "Your UniVote+ OTP: " + code);
        return saved;
    }

    @Transactional
    public boolean validateOtp(Student student, String code) {
        Optional<OtpCode> o = repo.findByStudentIdAndCode(student.getId(), code);
        if (o.isEmpty()) return false;
        OtpCode otp = o.get();
        if (otp.isUsed()) return false;
        if (otp.getExpiresAt().isBefore(LocalDateTime.now())) return false;
        otp.setUsed(true);
        repo.save(otp);
        return true;
    }
}
