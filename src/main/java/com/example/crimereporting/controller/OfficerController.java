package com.example.crimereporting.controller;

import com.example.crimereporting.entity.Complaint;
import com.example.crimereporting.entity.Officer;
import com.example.crimereporting.service.ComplaintService;
import com.example.crimereporting.service.OfficerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/officer")
public class OfficerController {

    @Autowired
    private ComplaintService complaintService;

    @Autowired
    private OfficerService officerService;

    @GetMapping("/dashboard")
    public String viewDashboard(Model model) {
        List<Complaint> complaints = complaintService.getAllComplaints();
        model.addAttribute("complaints", complaints);
        return "officer-dashboard";
    }

    @PostMapping("/update-status/{id}")
    public String updateStatus(@PathVariable Long id,
                               @RequestParam("status") String status,
                               @RequestParam(value = "officerId", required = false) Long officerId) {
        Officer officer = null;
        if (officerId != null) {
            officer = officerService.getOfficerById(officerId);
        }
        complaintService.updateComplaintStatus(id, status, officer);
        return "redirect:/officer/view/" +id;
    }

    @GetMapping("/view/{id}")
    public String viewComplaint(@PathVariable Long id, Model model) {
        Complaint complaint = complaintService.getComplaintById(id);
        if (complaint == null) {
            return "redirect:/officer/dashboard"; // fallback if not found
        }
        model.addAttribute("complaint", complaint);
        return "view-complaint"; // template name in /templates/
    }

}
