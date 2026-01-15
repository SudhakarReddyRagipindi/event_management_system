/*
 * You can use the following import statements
 *
 * import org.springframework.beans.factory.annotation.Autowired;
 * import org.springframework.web.bind.annotation.*;
 * 
 * import java.util.ArrayList;
 * import java.util.List;
 * 
 */

// Write your code here


package com.example.eventmanagementsystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.eventmanagementsystem.model.*;
import com.example.eventmanagementsystem.service.SponsorJpaService;
import java.util.*;

@RestController 
public class SponsorController{
    @Autowired 
    private SponsorJpaService sponsorjpaService;

    @GetMapping("/events/sponsors")
    public List<Sponsor> getAllSponsors(){
        return sponsorjpaService.getAllSponsors();
    }

    @PostMapping("/events/sponsors")
    public Sponsor addSponsor(@RequestBody Sponsor newSponsor){
        return sponsorjpaService.addSponsor(newSponsor);
    }
    
    @GetMapping("/events/sponsors/{sponsorId}")
    public Sponsor getSponsorsById(@PathVariable("sponsorId") int sponsorId){
        return sponsorjpaService.getSponsorsById(sponsorId);
    }

    @PutMapping("/events/sponsors/{sponsorId}")
    public Sponsor updateSponsor(@RequestBody Sponsor sponsor,@PathVariable("sponsorId") int sponsorId){
        return sponsorjpaService.updateSponsor(sponsor,sponsorId);
    }

    @DeleteMapping("/events/sponsors/{sponsorId}")
    public void deleteSponsor(@PathVariable("sponsorId") int sponsorId){
        sponsorjpaService.deleteSponsor(sponsorId);
    }

    @GetMapping("/sponsors/{sponsorId}/events")
    public List<Event> getAllEventsBySponsorId(@PathVariable("sponsorId") int sponsorId){
        return sponsorjpaService.getAllEventsBySponsorId(sponsorId);
    }
}


