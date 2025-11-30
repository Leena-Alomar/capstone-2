package com.example.capstone2.Controller;

import com.example.capstone2.API.ApiResponse;
import com.example.capstone2.Model.DropPoint;
import com.example.capstone2.Model.Item;
import com.example.capstone2.Repository.DropPointRepositroy;
import com.example.capstone2.Service.DropPointService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/dropPoint")
public class DropPointController {

    private final DropPointService dropPointService;

    @GetMapping("/get")
    public ResponseEntity<?> getDropPoint(){
        return ResponseEntity.status(200).body(dropPointService.getDropPoint());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addDropPoint(@RequestBody @Valid DropPoint dropPoint, Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        try{
            dropPointService.addDropPoint(dropPoint);
            return ResponseEntity.status(200).body(new ApiResponse("the drop point is added successfully"));
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateDropPoint(@PathVariable Integer id, @RequestBody @Valid DropPoint dropPoint,Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        try{
            return ResponseEntity.status(200).body(dropPointService.updateDropPoint(id,dropPoint));
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteDropPoint(@PathVariable Integer id){

            boolean isDeleted= dropPointService.deleteDropPoint(id);
            if(isDeleted){
                return ResponseEntity.status(200).body(new ApiResponse("the drop point is deleted successfully"));
            }
            return ResponseEntity.status(400).body(new ApiResponse("the drop item is not found"));

    }

    @GetMapping("/get/opend")
    public ResponseEntity<?> getopendDropPoints(){
        try{
            return  ResponseEntity.status(200).body(dropPointService.getOpeningHours());
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

    @GetMapping("/get/type/{type}")
    public ResponseEntity<?> searchByType(@PathVariable String type){
        try{
            return ResponseEntity.status(200).body(dropPointService.searchByType(type));
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }
}
