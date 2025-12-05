package com.example.Inscription.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {
    private final Client client;
    public GeminiService(Client client){
        this.client = client;
    }

    public String askGemini(String prompt){
        Client client = new Client();

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.5-flash",
                        prompt,
                        null);
        System.out.println("********DEBUT*********");
        System.out.println(response.text());
        System.out.println("********FIN*********");

        return response.text();
    }
}
