package com.campus.eventmanagement.repository;

import com.campus.eventmanagement.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistrationRepository extends JpaRepository<Registration, Long>
{
}
