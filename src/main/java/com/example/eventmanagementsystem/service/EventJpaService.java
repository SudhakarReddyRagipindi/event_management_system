/*
 * You can use the following import statements
 *
 * import org.springframework.beans.factory.annotation.Autowired;
 * import org.springframework.http.HttpStatus;
 * import org.springframework.stereotype.Service;
 * import org.springframework.web.server.ResponseStatusException;
 *
 * import java.util.*;
 *
 */


// Write your code here

package com.example.eventmanagementsystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.example.eventmanagementsystem.repository.EventJpaRepository;
import com.example.eventmanagementsystem.repository.EventRepository;
import com.example.eventmanagementsystem.repository.SponsorJpaRepository;

import com.example.eventmanagementsystem.model.*;
import java.util.*;

@Service 
public class EventJpaService implements EventRepository{
    @Autowired 
    private EventJpaRepository eventjpaRepository;

    @Autowired 
    private SponsorJpaRepository sponsorjpaRepository;

    @Override 
    public List<Event> getAllEvents(){
        return eventjpaRepository.findAll();
    }

    @Override 
    public Event addEvent(Event event){
        List<Integer> sponsorIds  = new ArrayList<>();
        for(Sponsor sponsor:event.getSponsors()){
            sponsorIds.add(sponsor.getSponsorId());
        }
        List<Sponsor> allSponsors = sponsorjpaRepository.findAllById(sponsorIds);
        if(sponsorIds.size()!=allSponsors.size()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"some sponsor id's are wrong");
        }
        event.setSponsors(allSponsors);
        eventjpaRepository.save(event);
        return event;
    }

    @Override 
    public Event getEventById(int eventId){
       Event event = eventjpaRepository.findById(eventId).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));
       return event;
    }

    @Override 
    public Event updateEvent(int eventId,Event event){
        try{
            Event exist = eventjpaRepository.findById(eventId).get();
            List<Integer> sponsorIds = new ArrayList<>();
            for(Sponsor sponsor:event.getSponsors()){
                sponsorIds.add(sponsor.getSponsorId());
            }
            List<Sponsor> allSponsors = sponsorjpaRepository.findAllById(sponsorIds);
            if(event.getEventName()!=null){
                exist.setEventName(event.getEventName());
            }
            if(event.getEventDate()!=null){
                exist.setEventDate(event.getEventDate());
            }
            if(sponsorIds.size()!=allSponsors.size()){
                throw new ResponseStatusException(HttpStatus.NOT_FOUND,"some sponsorId's are wrong");
            }
            exist.setSponsors(allSponsors);
            eventjpaRepository.save(exist);
            return exist;
        }
        catch(NoSuchElementException e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

    }

      @Override 
    public void deleteEvent(int eventId){
        Event event = eventjpaRepository.findById(eventId).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));
        for(Sponsor sponsor:event.getSponsors()){
            sponsor.getEvents().remove(event);
        }
        eventjpaRepository.deleteById(eventId);
        throw new ResponseStatusException(HttpStatus.NO_CONTENT);
     }

     @Override 
     public List<Sponsor> getSponsorByEventId(int eventId){
        Event event = eventjpaRepository.findById(eventId).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return event.getSponsors();
     }
}
