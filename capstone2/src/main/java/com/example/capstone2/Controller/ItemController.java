package com.example.capstone2.Controller;

import com.example.capstone2.API.ApiResponse;
import com.example.capstone2.Model.Item;
import com.example.capstone2.Model.Request;
import com.example.capstone2.Service.ItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/item")
public class ItemController {

    private final ItemService itemService;

    @GetMapping("/get")
    public ResponseEntity<?> getItem(){
        return ResponseEntity.status(200).body(itemService.getItem());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addItem(@RequestBody @Valid Item item, Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        try{
            itemService.addItem(item);
            return ResponseEntity.status(200).body(new ApiResponse("the item is added successfully"));
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateItem(@PathVariable Integer id, @RequestBody @Valid Item item,Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        try{
            return ResponseEntity.status(200).body(itemService.updateItem(id, item));
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteItem(@PathVariable Integer id){
        boolean isDeleted= itemService.deleteItem(id);
        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("the item is deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("the item is not found"));
    }

    @GetMapping("/get/eligibility")
    public ResponseEntity<?> getEligibilityItems(){
        try{
            return ResponseEntity.status(200).body(itemService.checkItemEligility());
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

    @GetMapping("/get/expiryDate/{id}")
    public ResponseEntity<?> getexpiryDate(@PathVariable Integer  id){
        try{
            return ResponseEntity.status(200).body(itemService.checkExpiryDate(id));
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

    @GetMapping("/get/argent")
    public ResponseEntity<?> getargentItems(){
        try{
            return ResponseEntity.status(200).body(itemService.checkItemArgent());
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

    @GetMapping("/get/itemCondition/{itemCondition}")
    public ResponseEntity<?> getByitemCondition(@PathVariable String itemCondition){
        try{
            return ResponseEntity.status(200).body(itemService.getByCondition(itemCondition));
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }
}
