/*
 * You can use the following import statements
 *
 * import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
 * 
 * import javax.persistence.*;
 * import java.util.List;
 * 
 */

// Write your code here

package com.example.eventmanagementsystem.model;

import com.fasterxml.jackson.annotation.*;
import com.example.eventmanagementsystem.model.*;
import jakarta.persistence.*;
import java.util.*;

@JsonPropertyOrder({"eventId","eventName","eventDate"})
@Entity
@Table(name = "event")
public class Event{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "date")
    private String date;

    @ManyToMany
    @JoinTable(name = "event_sponsor",joinColumns = @JoinColumn(name = "event_id"),inverseJoinColumns = @JoinColumn(name = "sponsor_id"))
    @JsonIgnoreProperties("events")
    private List<Sponsor> sponsors = new ArrayList<>();

    public Event(){}

    public Event(int id,String name,String date,List<Sponsor> sponsors){
        this.id = id;
        this.name = name;
        this.date = date;
        this.sponsors = sponsors;
    }

    public void setEventId(int id){
        this.id = id;
    }
    public int getEventId(){
        return this.id;
    }


    public void setEventName(String name){
        this.name = name;
    }
    public String getEventName(){
        return this.name;
    }


    public void setEventDate(String date){
        this.date = date;
    }
    public String getEventDate(){
        return this.date;
    }

    public void setSponsors(List<Sponsor> sponsors){
        this.sponsors = sponsors;
    }
    public List<Sponsor> getSponsors(){
        return this.sponsors;
    }
}