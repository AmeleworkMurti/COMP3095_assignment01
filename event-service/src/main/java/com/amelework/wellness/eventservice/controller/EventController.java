package com.amelework.wellness.eventservice.controller;

import com.amelework.wellness.eventservice.dto.ResourceDTO;
import com.amelework.wellness.eventservice.entity.Event;
import com.amelework.wellness.eventservice.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    @Autowired
    private EventService eventService;


    @GetMapping("/{id}/resources")
    public ResponseEntity<ResourceDTO[]> getEventResources(@PathVariable Long id) {
        return eventService.getEventById(id)
                .map(event -> ResponseEntity.ok(eventService.getResourcesForCategory(event.getCategory())))
                .orElse(ResponseEntity.notFound().build());
    }



    @GetMapping
    public List<Event> getEvents(@RequestParam(required = false) String date) {
        if (date != null) {
            LocalDate localDate = LocalDate.parse(date); // assumes format yyyy-MM-dd
            return eventService.getEventsByDate(localDate);
        }
        return eventService.getAllEvents();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Event> getEventById(@PathVariable Long id) {
        return eventService.getEventById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Event createEvent(@RequestBody Event event) {
        return eventService.createEvent(event);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Event> updateEvent(@PathVariable Long id, @RequestBody Event updatedEvent) {
        Event event = eventService.updateEvent(id, updatedEvent);
        if (event == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(event);
    }

    @PostMapping("/{id}/register")
    public ResponseEntity<Event> registerStudent(@PathVariable Long id, @RequestBody String studentName) {
        Event updatedEvent = eventService.registerStudent(id, studentName);
        if (updatedEvent != null) {
            return ResponseEntity.ok(updatedEvent);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/resources/{category}")
    public ResponseEntity<Object> getResourcesForCategory(@PathVariable String category) {
        ResourceDTO[] resources = eventService.getResourcesForCategory(category);
        return ResponseEntity.ok(resources);
    }


}
