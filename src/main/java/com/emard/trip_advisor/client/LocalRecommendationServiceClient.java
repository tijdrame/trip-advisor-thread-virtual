package com.emard.trip_advisor.client;

import com.emard.trip_advisor.dto.LocalRecommendations;
import lombok.RequiredArgsConstructor;
import org.springframework.web.client.RestClient;

@RequiredArgsConstructor
public class LocalRecommendationServiceClient {
    private final RestClient client;

    public LocalRecommendations getRecommendations(String airportCode){
        return this.client.get()
                .uri("{airportCode}", airportCode)
                .retrieve()
                .body(LocalRecommendations.class);
    }
}
