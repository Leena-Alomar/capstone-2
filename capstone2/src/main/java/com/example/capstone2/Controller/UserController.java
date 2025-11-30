package com.example.capstone2.Controller;

import com.example.capstone2.API.ApiResponse;
import com.example.capstone2.Model.User;
import com.example.capstone2.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUsers(){
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        try{
            userService.addUser(user);
            return ResponseEntity.status(200).body(new ApiResponse("the user is added successfully"));
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @RequestBody @Valid User user,Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        try{
            boolean isUpdated= userService.updateUser(id,user);
            if(isUpdated){
                return ResponseEntity.status(200).body(new ApiResponse("the user is updated successfully"));
            }else{
                return ResponseEntity.status(400).body(new ApiResponse("the user is not found"));
            }
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        boolean isDeleted= userService.deleteUser(id);
        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("the user is deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("the user is not found"));
    }

    @GetMapping("/get/badgedUser")
    public ResponseEntity<?> getBadgedUsers(){
        try{
            return ResponseEntity.status(200).body(userService.getBadgeUser());
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @GetMapping("/get/questuions")
    public ResponseEntity<?> getVlounteeringQuestions(@RequestParam String question){
        try{
            return ResponseEntity.status(200).body(userService.askVolunteering(question));
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @GetMapping("/get/notifications/{email}/{donationEventtId}")
    public ResponseEntity<?> getEventsNotifications(@PathVariable String email, @PathVariable Integer donationEventtId){
        try{
            userService.getNotifications(email, donationEventtId);
            return ResponseEntity.ok(new ApiResponse("Notification sent successfully to " + email));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(new ApiResponse(e.getMessage()));
        }
    }



}
