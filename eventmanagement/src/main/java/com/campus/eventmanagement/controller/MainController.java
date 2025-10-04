package com.campus.eventmanagement.controller;

import com.campus.eventmanagement.model.Event;
import com.campus.eventmanagement.model.Registration;
import com.campus.eventmanagement.model.Student;
import com.campus.eventmanagement.service.EventService;
import com.campus.eventmanagement.service.RegistrationService;
import com.campus.eventmanagement.service.StudentService;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api")
public class MainController {

    private final StudentService studentService;
    private final EventService eventService;
    private final RegistrationService regService;

    public MainController(StudentService studentService, EventService eventService, RegistrationService regService) {
        this.studentService = studentService;
        this.eventService = eventService;
        this.regService = regService;
    }

    // Student APIs
    @PostMapping("/students")
    public Student addStudent(@RequestBody Student s) { return studentService.addStudent(s); }

    @GetMapping("/students")
    public List<Student> getStudents() { return studentService.getAllStudents(); }

    // Event APIs
    @PostMapping("/events")
    public Event addEvent(@RequestBody Event e) { return eventService.addEvent(e); }

    @GetMapping("/events")
    public List<Event> getEvents() { return eventService.getAllEvents(); }

    // Registration APIs
    @PostMapping("/register/{studentId}/{eventId}")
    public Registration registerStudent(@PathVariable Long studentId, @PathVariable Long eventId) {
        return regService.registerStudent(studentId, eventId);
    }

    @GetMapping("/registrations")
    public List<Registration> getRegistrations() { return regService.getAllRegistrations(); }
}
