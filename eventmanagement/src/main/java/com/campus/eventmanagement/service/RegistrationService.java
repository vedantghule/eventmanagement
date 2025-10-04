package com.campus.eventmanagement.service;

import com.campus.eventmanagement.model.Registration;
import java.util.List;

public interface RegistrationService {
    Registration registerStudent(Long studentId, Long eventId);
    List<Registration> getAllRegistrations();
}
