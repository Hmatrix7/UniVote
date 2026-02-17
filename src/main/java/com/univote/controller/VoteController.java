package com.univote.controller;

import com.univote.model.Candidate;
import com.univote.model.Student;
import com.univote.service.CandidateService;
import com.univote.service.OtpService;
import com.univote.service.StudentService;
import com.univote.service.VoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/vote")
public class VoteController {
    private final OtpService otpService;
    private final StudentService studentService;
    private final CandidateService candidateService;
    private final VoteService voteService;

    public VoteController(OtpService otpService, StudentService studentService, CandidateService candidateService, VoteService voteService) {
        this.otpService = otpService;
        this.studentService = studentService;
        this.candidateService = candidateService;
        this.voteService = voteService;
    }

    private Long currentStudentId() {
        Object p = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (p instanceof String s && s.startsWith("STUDENT:")) return Long.parseLong(s.split(":")[1]);
        return null;
    }

    @PostMapping("/request-otp")
    public ResponseEntity<?> requestOtp(@RequestBody Map<String, String> body) {
        Long studentId = currentStudentId();
        if (studentId == null) return ResponseEntity.status(401).build();
        Student s = studentService.findById(studentId).orElse(null);
        if (s == null) return ResponseEntity.status(404).body(Map.of("error", "student not found"));
        if (s.isVoted()) return ResponseEntity.badRequest().body(Map.of("error", "already voted"));
        Long candidateId = Long.parseLong(body.get("candidateId"));
        Candidate c = candidateService.find(candidateId);
        if (c == null || !c.isApproved()) return ResponseEntity.badRequest().body(Map.of("error", "invalid candidate"));
        otpService.generateOtpFor(s);
        return ResponseEntity.ok(Map.of("message", "otp_sent"));
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verifyAndCast(@RequestBody Map<String, String> body) {
        Long studentId = currentStudentId();
        if (studentId == null) return ResponseEntity.status(401).build();
        Student s = studentService.findById(studentId).orElse(null);
        if (s == null) return ResponseEntity.status(404).body(Map.of("error", "student not found"));
        if (s.isVoted()) return ResponseEntity.badRequest().body(Map.of("error", "already voted"));
        String code = body.get("otp");
        Long candidateId = Long.parseLong(body.get("candidateId"));
        Candidate c = candidateService.find(candidateId);
        if (c == null || !c.isApproved()) return ResponseEntity.badRequest().body(Map.of("error", "invalid candidate"));
        boolean ok = otpService.validateOtp(s, code);
        if (!ok) return ResponseEntity.badRequest().body(Map.of("error", "invalid_or_expired_otp"));
        voteService.castVote(s, c);
        studentService.save(s);
        return ResponseEntity.ok(Map.of("message", "vote_cast"));
    }
}
