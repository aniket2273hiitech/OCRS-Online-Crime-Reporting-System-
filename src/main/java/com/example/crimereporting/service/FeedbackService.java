package com.example.crimereporting.service;

import com.example.crimereporting.entity.Feedback;
import com.example.crimereporting.entity.Complaint;
import com.example.crimereporting.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    public Feedback addFeedback(Feedback feedback, Complaint complaint) {
        feedback.setComplaint(complaint);
        feedback.setDate(LocalDateTime.now());
        return feedbackRepository.save(feedback);
    }

    public List<Feedback> getFeedbacksByComplaint(Complaint complaint) {
        return feedbackRepository.findByComplaint(complaint);
    }
}
