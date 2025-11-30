package com.example.capstone2.Service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class OpenaiService {


    @Value("${openai.api.key}")
    private String apiKey;


    private final WebClient webClient = WebClient.builder()
            .baseUrl("https://api.openai.com/v1/chat/completions")
            .build();


    public String askAI(String prompt){

        String body = "{\n" +
                "  \"model\": \"gpt-4o-mini\",\n" +
                "  \"messages\": [\n" +
                "    {\"role\": \"user\", \"content\": \"" + prompt + "\"}\n" +
                "  ]\n" +
                "}";

        return webClient.post()
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .bodyValue(body)
                .retrieve()
                .onStatus(status -> status.value() == 429,
                        response -> response.bodyToMono(String.class)
                                .map(msg -> new RuntimeException("OpenAI Rate Limit: " + msg))
                )
                .bodyToMono(String.class)
                .block();
    }
}


