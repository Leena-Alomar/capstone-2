package com.example.capstone2.Controller;

import com.example.capstone2.Service.OpenaiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/openai")
@RequiredArgsConstructor
public class OpenaiController {


    private final OpenaiService openaiService;


    @GetMapping("/ask")
    public ResponseEntity<?> askAI(@RequestParam String question){

        String answer = openaiService.askAI(question);

        return ResponseEntity.status(200).body(answer);

    }
}

