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
import java.util.*;

public interface SponsorRepository{
    List<Sponsor> getAllSponsors();
    Sponsor addSponsor(Sponsor newSponsor);

    Sponsor getSponsorsById(int sponsorId);

    Sponsor updateSponsor(Sponsor sponsor,int sponsorId);
    void deleteSponsor(int sponsorId);

    List<Event> getAllEventsBySponsorId(int sponsorId);
}