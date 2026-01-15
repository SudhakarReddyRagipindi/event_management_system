package com.example.eventmanagementsystem.controller;

import com.example.eventmanagementsystem.service.EventJpaService;
import com.example.eventmanagementsystem.model.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController 
public class EventController{
    @Autowired 
    private EventJpaService eventjpaService;

    @GetMapping("/events")
    public List<Event> getAllEvents(){
        return eventjpaService.getAllEvents();
    }
    @PostMapping("/events")
    public Event addEvent(@RequestBody Event event){
        return eventjpaService.addEvent(event);
    }

    @GetMapping("/events/{eventId}")
    public Event getEventById(@PathVariable("eventId") int eventId){
        return eventjpaService.getEventById(eventId);
    }

    @PutMapping("/events/{eventId}")
    public Event updateEvent(@PathVariable("eventId") int eventId,@RequestBody Event event){
        return eventjpaService.updateEvent(eventId,event);
    }

    @DeleteMapping("/events/{eventId}")
    public void deleteEvent(@PathVariable("eventId") int eventId){
        eventjpaService.deleteEvent(eventId);
    }

    @GetMapping("/events/{eventId}/sponsors")
    public List<Sponsor> getSponsorByEventId(@PathVariable("eventId") int eventId){
        return eventjpaService.getSponsorByEventId(eventId);
    }
    

    
}