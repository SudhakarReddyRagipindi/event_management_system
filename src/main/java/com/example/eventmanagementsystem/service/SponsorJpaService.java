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


import com.example.eventmanagementsystem.model.*;
import com.example.eventmanagementsystem.repository.SponsorRepository;
import com.example.eventmanagementsystem.repository.SponsorJpaRepository;
import com.example.eventmanagementsystem.repository.EventJpaRepository;
import java.util.*;
@Service
public class SponsorJpaService implements SponsorRepository{
    @Autowired 
    private SponsorJpaRepository sponsorjpaRepository;
    @Autowired 
    private EventJpaRepository eventjpaRepository;


    @Override 
    public List<Sponsor> getAllSponsors(){
        List<Sponsor> sponsorsList = sponsorjpaRepository.findAll();
        return new ArrayList<>(sponsorsList);
    }
    

    @Override 
    public Sponsor addSponsor(Sponsor newSponsor){
        List<Integer> eventIds = new ArrayList<>();
        for(Event event:newSponsor.getEvents()){
            eventIds.add(event.getEventId());
        }
        List<Event> allEvents = eventjpaRepository.findAllById(eventIds);
        if(eventIds.size()!=allEvents.size()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        newSponsor.setEvents(allEvents);
        sponsorjpaRepository.save(newSponsor);
        return newSponsor;
    }


    @Override 
    public Sponsor getSponsorsById(int sponsorId){
        Sponsor sponsor = sponsorjpaRepository.findById(sponsorId).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return sponsor;
    }

    @Override 
    public Sponsor updateSponsor(Sponsor sponsor,int sponsorId){
        List<Integer> eventIds = new ArrayList<>();

            Sponsor exist = sponsorjpaRepository.findById(sponsorId).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));
            for(Event event:sponsor.getEvents()){
                eventIds.add(event.getEventId());
            }
            if(sponsor.getSponsorName()!=null){
                exist.setSponsorName(sponsor.getSponsorName());
            }
            if(sponsor.getSponsorIndustry()!=null){
                exist.setSponsorIndustry(sponsor.getSponsorIndustry());
            }
            
            List<Event> allEvents = eventjpaRepository.findAllById(eventIds);
            if(allEvents.size()!=eventIds.size()){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
            }
            exist.setEvents(allEvents);
            sponsorjpaRepository.save(exist);
            return exist;
        }

        @Override 
        public void deleteSponsor(int sponsorId){
            Sponsor sponsor = sponsorjpaRepository.findById(sponsorId).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));
            for(Event event:sponsor.getEvents()){
                event.getSponsors().remove(sponsor);
            }
            sponsorjpaRepository.deleteById(sponsorId);
            throw new ResponseStatusException(HttpStatus.NO_CONTENT);
        }

        @Override 
        public List<Event> getAllEventsBySponsorId(int sponsorId){
            Sponsor sponsor = sponsorjpaRepository.findById(sponsorId).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));
            List<Event> events = sponsor.getEvents();
            return events;
        }
}