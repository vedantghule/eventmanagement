package com.campus.eventmanagement.service;

import com.campus.eventmanagement.model.Event;
import java.util.List;

public interface EventService {
    Event addEvent(Event event);
    List<Event> getAllEvents();
    Event getEventById(Long id);
}
