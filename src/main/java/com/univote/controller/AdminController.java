package com.univote.controller;

import com.univote.model.Candidate;
import com.univote.model.Student;
import com.univote.repository.StudentRepository;
import com.univote.service.CandidateService;
import com.univote.service.ElectionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final CandidateService candidateService;
    private final StudentRepository studentRepository;
    private final ElectionService electionService;

    public AdminController(CandidateService candidateService, StudentRepository studentRepository, ElectionService electionService) {
        this.candidateService = candidateService;
        this.studentRepository = studentRepository;
        this.electionService = electionService;
    }

    @GetMapping("/candidates")
    public ResponseEntity<List<Candidate>> allCandidates() { return ResponseEntity.ok(candidateService.all()); }

    @PostMapping("/candidates/{id}/approve")
    public ResponseEntity<?> approve(@PathVariable Long id) {
        Candidate c = candidateService.find(id);
        if (c == null) return ResponseEntity.notFound().build();
        c.setApproved(true);
        candidateService.save(c);
        return ResponseEntity.ok("approved");
    }

    @GetMapping("/students")
    public ResponseEntity<List<Student>> students() { return ResponseEntity.ok(studentRepository.findAll()); }

    @PostMapping("/start")
    public ResponseEntity<?> startElection() { electionService.start(); return ResponseEntity.ok("started"); }

    @PostMapping("/end")
    public ResponseEntity<?> endElection() { electionService.end(); return ResponseEntity.ok("ended"); }
}
