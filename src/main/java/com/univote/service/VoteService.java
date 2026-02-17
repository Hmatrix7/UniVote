package com.univote.service;

import com.univote.model.Candidate;
import com.univote.model.Student;
import com.univote.model.Vote;
import com.univote.repository.VoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoteService {
    private final VoteRepository voteRepository;

    public VoteService(VoteRepository voteRepository) { this.voteRepository = voteRepository; }

    public Vote castVote(Student student, Candidate candidate) {
        Vote v = new Vote();
        v.setStudent(student);
        v.setCandidate(candidate);
        student.setVoted(true);
        return voteRepository.save(v);
    }

    public List<Vote> allVotes() { return voteRepository.findAll(); }
}
