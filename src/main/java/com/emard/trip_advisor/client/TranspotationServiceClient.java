package com.emard.trip_advisor.client;

import com.emard.trip_advisor.dto.Transportation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.client.RestClient;

@RequiredArgsConstructor
public class TranspotationServiceClient {
    private final RestClient client;

    public Transportation getTransportation(String airportCode){
        return this.client.get()
                .uri("{airportCode}", airportCode)
                .retrieve()
                .body(Transportation.class);
    }
}
