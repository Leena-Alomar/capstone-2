package com.example.capstone2.Controller;

import com.example.capstone2.API.ApiResponse;
import com.example.capstone2.Model.Request;
import com.example.capstone2.Model.User;
import com.example.capstone2.Service.RequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/request")
public class RequestController {

    private final RequestService requestService;

    @GetMapping("/get")
    public ResponseEntity<?> getRequest(){
        return ResponseEntity.status(200).body(requestService.getRequest());
    }

    @PostMapping("/add/{userId}")
    public ResponseEntity<?> addRequest(@RequestBody @Valid Request request,@PathVariable Integer userId, Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        try{
            requestService.addRequest(request,userId);
            return ResponseEntity.status(200).body(new ApiResponse("the request is added successfully"));
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

    @PutMapping("/update/{id}/{userId}")
    public ResponseEntity<?> updateRequest(@PathVariable Integer id, @RequestBody @Valid Request request,@PathVariable Integer userId,Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        try{
            return ResponseEntity.status(200).body(requestService.updateRequest(id,request,userId));
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @DeleteMapping("/delete/{id}/{userId}")
    public ResponseEntity<?> deleteRequest(@PathVariable Integer id,@PathVariable Integer userId){
        boolean isDeleted= requestService.deleteRequest(id,userId);
        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("the request is deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("the request is not found"));
    }

    @GetMapping("/get/pendingRequest")
    public ResponseEntity<?> getPendingRequest(){
        try{
            return ResponseEntity.status(200).body(requestService.getOldRequests());
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }


    @GetMapping("/get/uncompleteRequests")
    public ResponseEntity<?> getUncompleteRequest(){
        try{
            return ResponseEntity.status(200).body(requestService.getUncompleterequests());
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }


    @PutMapping("/update/status/{id}/{userId}/{status}")
    public ResponseEntity<?> updateStatus(@PathVariable Integer id,@PathVariable Integer userId,@PathVariable String status){
        try{
            return ResponseEntity.status(200).body(requestService.updateStatus(id,userId,status));
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }


    @GetMapping("/get/qrcode/{id}")
    public ResponseEntity<?> getQrCode(@PathVariable Integer id){
        try{
            return ResponseEntity.status(200).body(requestService.getQrCode(id));
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }
}
