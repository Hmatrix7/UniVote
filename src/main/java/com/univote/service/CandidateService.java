package com.univote.service;

import com.univote.model.Candidate;
import com.univote.repository.CandidateRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateService {
    private final CandidateRepository candidateRepository;

    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    public Candidate addCandidate(Candidate c) { return candidateRepository.save(c); }
    public List<Candidate> approvedCandidates() { return candidateRepository.findByApprovedTrue(); }
    public List<Candidate> all() { return candidateRepository.findAll(); }
    public Candidate find(Long id) { return candidateRepository.findById(id).orElse(null); }
    public Candidate save(Candidate c) { return candidateRepository.save(c); }
}
