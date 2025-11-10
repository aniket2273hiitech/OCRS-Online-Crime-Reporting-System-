package com.example.crimereporting.repository;

import com.example.crimereporting.entity.Feedback;
import com.example.crimereporting.entity.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    List<Feedback> findByComplaint(Complaint complaint);
}
