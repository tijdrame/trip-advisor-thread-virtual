package com.emard.trip_advisor;

import com.emard.trip_advisor.dto.Accommodation;
import com.emard.trip_advisor.dto.FlightReservationRequest;
import com.emard.trip_advisor.dto.FlightReservationResponse;
import com.emard.trip_advisor.dto.Weather;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;

import java.time.LocalDate;
import java.util.List;

@Slf4j
public class RestClientTests {

    @Test
    void simpleGet() {
        RestClient client = RestClient.create();
        var response = client.get()
                .uri("http://localhost:7070/sec02/weather/JFK")
                .retrieve()
                .body(Weather.class);
        log.info("response: {}", response);
    }

    @Test
    void baseUrl() {
        RestClient client = RestClient.builder()
                //.baseUrl("http://localhost:7070/sec02/weather/")
                .baseUrl("http://localhost:7070/sec02/weather/")
                .build();
        var response = client.get()
                //.uri("JFK")
                .uri("{code}","JFK")
                .retrieve()
                .body(Weather.class);
        log.info("response: {}", response);
    }

    @Test
    void listResponse() {
        RestClient client = RestClient.builder()
                .baseUrl("http://localhost:7070/sec02/accommodations/")
                .build();
        var response = client.get()
                //.uri("JFK")
                .uri("{code}","LAS")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Accommodation>>() {
                });
        log.info("response: {}", response);
    }

    @Test
    void postRequest() {
        RestClient client = RestClient.builder()
                .baseUrl("http://localhost:7070/sec03/flight/reserve")
                .build();
        var request = FlightReservationRequest.builder()
                .departure("ATL")
                .arrival("LAS")
                .flightNumber("UA789")
                .tripDate(LocalDate.now())
                .build();
        var response = client.post()
                .body(request)
                .retrieve()
                .body(FlightReservationResponse.class);
        log.info("response: {}", response);
    }
}
