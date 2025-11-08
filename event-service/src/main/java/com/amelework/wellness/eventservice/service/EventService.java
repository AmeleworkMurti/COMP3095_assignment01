package com.amelework.wellness.eventservice.service;

import com.amelework.wellness.eventservice.dto.ResourceDTO;
import com.amelework.wellness.eventservice.entity.Event;
import com.amelework.wellness.eventservice.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    private final EventRepository eventRepository;
    private final RestTemplate restTemplate;

    private final String RESOURCE_SERVICE_URL = "http://wellness-resource-service:8081/api/resources?category=";

    // Constructor injection
    public EventService(EventRepository eventRepository, RestTemplate restTemplate) {
        this.eventRepository = eventRepository;
        this.restTemplate = restTemplate;
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Optional<Event> getEventById(Long id) {
        return eventRepository.findById(id);
    }

    public List<Event> getEventsByDate(LocalDate date) {
        return eventRepository.findByDate(date);
    }

    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    public Event updateEvent(Long id, Event updatedEvent) {
        return eventRepository.findById(id)
                .map(event -> {
                    event.setTitle(updatedEvent.getTitle());
                    event.setDescription(updatedEvent.getDescription());
                    event.setDate(updatedEvent.getDate());
                    event.setLocation(updatedEvent.getLocation());
                    event.setCapacity(updatedEvent.getCapacity());
                    event.setRegisteredStudents(updatedEvent.getRegisteredStudents());
                    return eventRepository.save(event);
                })
                .orElse(null);
    }

    public Event registerStudent(Long id, String studentName) {
        return eventRepository.findById(id)
                .map(event -> {
                    event.getRegisteredStudents().add(studentName);
                    return eventRepository.save(event);
                })
                .orElse(null);
    }


    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }

    public ResourceDTO[] getResourcesForCategory(String category) {
        String url = "http://wellness-resource-service:8081/resources?category=" + category;
        return restTemplate.getForObject(url, ResourceDTO[].class);
    }
}
