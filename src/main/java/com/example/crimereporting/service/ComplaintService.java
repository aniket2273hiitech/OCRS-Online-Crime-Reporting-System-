package com.example.crimereporting.service;

import com.example.crimereporting.entity.Complaint;
import com.example.crimereporting.entity.Officer;
import com.example.crimereporting.entity.User;
import com.example.crimereporting.repository.ComplaintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepository;

    // 📝 File a new complaint
    public Complaint fileComplaint(Complaint complaint, User user) {
        complaint.setUser(user);
        complaint.setDate(LocalDate.now());
        complaint.setStatus("Pending");
        return complaintRepository.save(complaint);
    }

    // 🔍 Get complaints by user
    public List<Complaint> getComplaintsByUser(User user) {
        return complaintRepository.findByUser(user);
    }

    // 🔍 Get all complaints (for officers/admin)
    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    // 🔍 Get single complaint by ID
    public Complaint getComplaintById(Long id) {
        return complaintRepository.findById(id).orElse(null);
    }

    // 🔄 Update complaint status / assign officer
    public Complaint updateComplaintStatus(Long id, String status, Officer officer) {
        Complaint complaint = getComplaintById(id);
        if (complaint != null) {
            complaint.setStatus(status);
            if (officer != null) {
                complaint.setAssignedOfficer(officer);
            }
            return complaintRepository.save(complaint);
        }
        return null;
    }

    //  Delete complaint (optional use)
    public void deleteComplaint(Long id) {
        complaintRepository.deleteById(id);
    }
}
