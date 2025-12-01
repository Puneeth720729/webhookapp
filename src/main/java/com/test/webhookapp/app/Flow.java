package com.test.webhookapp.app;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

public class Flow {

    private final WebClient webClient;

    public Flow(WebClient webClient) {
        this.webClient = webClient;
    }

    public void execute() throws Exception {

        // Step 1: Call API-1
        Map<String, String> body = Map.of(
                "name", "Puneeth Ram Burugupalli",
                "regNo", "22BCE20237",
                "email", "puneeth.22bce20237@vitapstudent.ac.in"
        );

        Response resp = webClient.post()
                .uri("https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(Response.class)
                .block();

        System.out.println("WEBHOOK: " + resp.getWebhook());
        System.out.println("TOKEN: " + resp.getAccessToken());

        // Step 2: Load your SQL (file at project root)
        String finalQuery = Files.readString(Path.of("finalQuery.sql"));

        // Step 3: Submit final SQL
        Map<String, String> answer = Map.of("finalQuery", finalQuery);

        String result = webClient.post()
        .uri(resp.getWebhook())
        .header("Authorization", resp.getAccessToken())  
        .contentType(MediaType.APPLICATION_JSON)
        .bodyValue(answer)
        .retrieve()
        .bodyToMono(String.class)
        .block();


        System.out.println("RESPONSE: " + result);
    }
}
