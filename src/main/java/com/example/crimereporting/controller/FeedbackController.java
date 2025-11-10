package com.example.crimereporting.controller;

import com.example.crimereporting.entity.Complaint;
import com.example.crimereporting.entity.Feedback;
import com.example.crimereporting.service.ComplaintService;
import com.example.crimereporting.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/feedback")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @Autowired
    private ComplaintService complaintService;

    @GetMapping("/view/{id}")
    public String viewFeedbacks(@PathVariable Long id, Model model) {
        Complaint complaint = complaintService.getComplaintById(id);
        List<Feedback> feedbacks = feedbackService.getFeedbacksByComplaint(complaint);
        model.addAttribute("feedbacks", feedbacks);
        return "view-feedbacks";
    }
}
