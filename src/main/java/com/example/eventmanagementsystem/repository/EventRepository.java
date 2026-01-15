/*
 * You can use the following import statements
 *
 * import java.util.ArrayList;
 * import java.util.List;
 * 
 */

// Write your code here

package com.example.eventmanagementsystem.repository;

import com.example.eventmanagementsystem.model.*;

import java.util.ArrayList;
import java.util.List;

public interface EventRepository{
    List<Event> getAllEvents();
    Event addEvent(Event event);
    Event getEventById(int eventId);
    Event updateEvent(int eventId,Event event);
    void deleteEvent(int eventId);
    List<Sponsor> getSponsorByEventId(int eventId);
}