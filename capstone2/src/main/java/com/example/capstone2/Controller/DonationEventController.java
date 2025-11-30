package com.example.capstone2.Controller;

import com.example.capstone2.API.ApiResponse;
import com.example.capstone2.Model.DonationEvent;
import com.example.capstone2.Model.DropPoint;
import com.example.capstone2.Service.DonationEventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/donationEvent")
public class DonationEventController {

    private  final DonationEventService donationEventService;

    @GetMapping("/get")
    public ResponseEntity<?> getDonationEvent(){
        return ResponseEntity.status(200).body(donationEventService.getDonationEvent());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addDonationEvent(@RequestBody @Valid DonationEvent donationEvent, Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        try {
            donationEventService.addDonationEvent(donationEvent);
            return ResponseEntity.status(200).body(new ApiResponse("the donation point is added successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateDonationEvent(@PathVariable Integer id, @RequestBody @Valid DonationEvent donationEvent,Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        try{

            return ResponseEntity.status(200).body(donationEventService.updateDonationEvent(id,donationEvent));
        }catch (IllegalArgumentException e){
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteDonationEvent(@PathVariable Integer id){
        try{
            boolean isDeleted= donationEventService.deleteDonationEvent(id);
            if(isDeleted){
                return ResponseEntity.status(200).body(new ApiResponse("the donation event is deleted successfully"));
            }else{
                return ResponseEntity.status(400).body(new ApiResponse("the donation event is not found"));
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

    @GetMapping("/get/weekEvents")
    public ResponseEntity<?> getNextWeekEvents(){
        try{
            return  ResponseEntity.status(200).body(donationEventService.getNextWeekEvents());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

    @GetMapping("/get/location/{location}")
    public ResponseEntity<?> getByLocation(@PathVariable String location){
        try{
            return  ResponseEntity.status(200).body(donationEventService.getByLocation(location));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

    @GetMapping("/get/droppointEvent/{dropPointId}")
    public ResponseEntity<?> getEventByDropPointId(@PathVariable Integer dropPointId){
        try{
            return  ResponseEntity.status(200).body(donationEventService.getEventByDropPointId(dropPointId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }


    @GetMapping("/get/dynamicPoster/{id}")
    public ResponseEntity<?> getDynamicPoster(@PathVariable Integer id){
        try{
            return  ResponseEntity.status(200).body(donationEventService.getDynamicEventPoster(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

}
