package com.example.healthmitra.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")
public class ChatController {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.url}")
    private String apiUrl;

    @PostMapping
    public ResponseEntity<String> getChatResponse(@RequestBody Map<String, String> request) {
        String userMessage = request.get("message");
        String prompt = "You are HealthMitra, an AI health assistant for an app aligned with UN SDG 3. " +
                        "Answer this health-related query concisely and friendly: '" + userMessage + "'. " +
                        "Always add a disclaimer that you are an AI, not a real doctor.";

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        String jsonBody = "{\"contents\":[{\"parts\":[{\"text\":\"" + prompt.replace("\"", "\\\"") + "\"}]}]}";
        HttpEntity<String> entity = new HttpEntity<>(jsonBody, headers);

        try {
            ResponseEntity<String> response = restTemplate.exchange(
                apiUrl + "?key=" + apiKey, HttpMethod.POST, entity, String.class
            );
            return ResponseEntity.ok(response.getBody());
        } catch (Exception e) {
            // This line prints the REAL error to your VS Code terminal
            System.out.println("🚨 REAL GOOGLE ERROR: " + e.getMessage());
            return ResponseEntity.status(500).body("{\"error\": \"AI Engine offline.\"}");
        }
    }
}