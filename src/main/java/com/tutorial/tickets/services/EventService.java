package com.tutorial.tickets.services;

import com.tutorial.tickets.domain.CreateEventRequest;
import com.tutorial.tickets.domain.entities.Event;

import java.util.UUID;

public interface EventService {
    Event createEvent(UUID organizerId, CreateEventRequest event);
}
