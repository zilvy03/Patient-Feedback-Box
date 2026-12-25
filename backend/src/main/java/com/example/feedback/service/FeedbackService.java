package com.example.feedback.service;

import com.example.feedback.model.Feedback;
import com.example.feedback.repository.FeedbackRepository;
import java.time.Instant;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class FeedbackService {
    private final FeedbackRepository repository;

    public FeedbackService(FeedbackRepository repository) {
        this.repository = repository;
    }

    public List<Feedback> getAll() {
        return repository.findAllByOrderByCreatedAtDesc();
    }

    public Feedback add(Feedback feedback) {
        feedback.setId(null);
        feedback.setCreatedAt(Instant.now());
        return repository.save(feedback);
    }
}
