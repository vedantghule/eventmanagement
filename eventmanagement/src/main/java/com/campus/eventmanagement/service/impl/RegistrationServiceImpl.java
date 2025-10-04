package com.campus.eventmanagement.service.impl;

import com.campus.eventmanagement.model.*;
import com.campus.eventmanagement.repository.*;
import com.campus.eventmanagement.service.RegistrationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistrationServiceImpl implements RegistrationService {

    private final RegistrationRepository regRepo;
    private final StudentRepository studentRepo;
    private final EventRepository eventRepo;

    public RegistrationServiceImpl(RegistrationRepository regRepo, StudentRepository studentRepo, EventRepository eventRepo) {
        this.regRepo = regRepo;
        this.studentRepo = studentRepo;
        this.eventRepo = eventRepo;
    }

    @Override
    public Registration registerStudent(Long studentId, Long eventId) {
        Student s = studentRepo.findById(studentId).orElseThrow(() -> new RuntimeException("Student not found!"));
        Event e = eventRepo.findById(eventId).orElseThrow(() -> new RuntimeException("Event not found!"));

        Registration r = new Registration();
        r.setStudent(s);
        r.setEvent(e);

        return regRepo.save(r);
    }

    @Override
    public List<Registration> getAllRegistrations() {
        return regRepo.findAll();
    }
}
