package com.campus.eventmanagement.controller;

import org.springframework.ui.Model;
import com.campus.eventmanagement.model.Event;
import com.campus.eventmanagement.model.Student;
import com.campus.eventmanagement.service.EventService;
import com.campus.eventmanagement.service.RegistrationService;
import com.campus.eventmanagement.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class UIController {

    private final StudentService studentService;
    private final EventService eventService;
    private final RegistrationService regService;

    public UIController(StudentService studentService, EventService eventService, RegistrationService regService) {
        this.studentService = studentService;
        this.eventService = eventService;
        this.regService = regService;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/students")
    public String students(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "students";
    }

    @PostMapping("/students")
    public String addStudent(Student s) {
        studentService.addStudent(s);
        return "redirect:/students";
    }

    @GetMapping("/events")
    public String events(Model model) {
        model.addAttribute("events", eventService.getAllEvents());
        return "events";
    }

    @PostMapping("/events")
    public String addEvent(Event e) {
        eventService.addEvent(e);
        return "redirect:/events";
    }

    @GetMapping("/registrations")
    public String registrations(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        model.addAttribute("events", eventService.getAllEvents());
        model.addAttribute("registrations", regService.getAllRegistrations());
        return "registrations";
    }

    @PostMapping("/registrations")
    public String register(@RequestParam Long studentId, @RequestParam Long eventId) {
        regService.registerStudent(studentId, eventId);
        return "redirect:/registrations";
    }
}
