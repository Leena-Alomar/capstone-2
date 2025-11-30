package com.example.capstone2.Service;

import com.example.capstone2.Model.DonationEvent;
import com.example.capstone2.Model.DropPoint;
import com.example.capstone2.Repository.DonationEventRepository;
import com.example.capstone2.Repository.DropPointRepositroy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DonationEventService {

    private final DonationEventRepository donationEventRepository;
    private final DropPointRepositroy dropPointRepositroy;
    private final OpenaiService openaiService;
    private  final SendEmailService sendEmailService;

    public List<DonationEvent> getDonationEvent(){
        return donationEventRepository.findAll();
    }

    public void addDonationEvent(DonationEvent donationEvent){
        if(!dropPointRepositroy.existsById(donationEvent.getDropPointId())){
            throw new IllegalArgumentException("the drop point id is not found");
        }
        donationEventRepository.save(donationEvent);
    }

    public DonationEvent updateDonationEvent(Integer id ,DonationEvent donationEvent){
        DonationEvent oldDonationEvent=donationEventRepository.findDonationEventById(id);

        if(oldDonationEvent==null){
            throw new IllegalArgumentException("the donation event id is not found");
        }

        if(!dropPointRepositroy.existsById(donationEvent.getDropPointId())){
            throw new IllegalArgumentException("the drop point id is not found");
        }
        oldDonationEvent.setName(donationEvent.getName());
        oldDonationEvent.setDescription(donationEvent.getDescription());
        oldDonationEvent.setStartDate(donationEvent.getStartDate());
        oldDonationEvent.setEndDate(donationEvent.getEndDate());
        oldDonationEvent.setLocation(donationEvent.getLocation());
        oldDonationEvent.setDropPointId(donationEvent.getDropPointId());
        return donationEventRepository.save(oldDonationEvent);

    }

    public boolean deleteDonationEvent(Integer id){
        DonationEvent donationEvent=donationEventRepository.findDonationEventById(id);
        if(donationEvent==null){
            return false;
        }
        donationEventRepository.delete(donationEvent);
        return true;
    }

    //    Extra EndPoint 13:
    public List<DonationEvent> getNextWeekEvents(){
        LocalDate nextWeek=LocalDate.now().plusDays(7);
        List<DonationEvent> weekEvents=donationEventRepository.findDonationEventByStartDate(nextWeek);
        if(weekEvents.isEmpty()){
            throw new IllegalArgumentException("there is no donation event found next week");
        }
        return weekEvents;
    }

    //    Extra EndPoint 14:
    public List<DonationEvent> getByLocation(String location){
        List<DonationEvent> locationEvent=donationEventRepository.findDonationEventByLocation(location);
        if(locationEvent.isEmpty()){
            throw new IllegalArgumentException("there is no donation event found ");
        }
        return locationEvent;
    }

    //    Extra EndPoint 15:
    public List<DonationEvent> getEventByDropPointId(Integer dropPointId){
        List<DonationEvent> event=donationEventRepository.findDonationEventByDropPointId(dropPointId);
        if(event.isEmpty()) {
            throw new IllegalArgumentException("there is no donation event found ");
        }
        return event;
    }

    //    Extra EndPoint Bouns 1:
    public String getDynamicEventPoster(Integer id){
        DonationEvent donationEvent=donationEventRepository.findDonationEventById(id);
        String prompt="Create a short, catchy description for a donation event named" +donationEvent.getName()+"at "+donationEvent.getLocation()
        +" on "+donationEvent.getStartDate()+".";
        return openaiService.askAI(prompt);
    }



}
