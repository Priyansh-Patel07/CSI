package com.csi.suffix.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class CodeforcesService {

    private final WebClient webClient;

    public CodeforcesService() {
        this.webClient = WebClient.builder()
                .baseUrl("https://codeforces.com/api")
                .build();
    }

    public String getUserSubmissions(String handle) {
        return webClient.get()
                .uri("/user.status?handle=" + handle)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}