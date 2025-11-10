package com.example.crimereporting.service;

import com.example.crimereporting.entity.Officer;
import com.example.crimereporting.repository.OfficerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OfficerService {

    @Autowired
    private OfficerRepository officerRepository;

    public List<Officer> getAllOfficers() {
        return officerRepository.findAll();
    }

    public Officer saveOfficer(Officer officer) {
        return officerRepository.save(officer);
    }

    public Officer getOfficerById(Long id) {
        return officerRepository.findById(id).orElse(null);
    }
}
