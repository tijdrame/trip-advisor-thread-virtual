package com.emard.tripadvisor.service;

import com.emard.tripadvisor.client.*;
import com.emard.tripadvisor.dto.TripPlan;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

@RequiredArgsConstructor
@Service
@Slf4j
public class TripPlanService {
    private final EventServiceClient eventServiceClient;
    private final WeatherServiceClient weatherServiceClient;
    private final AccommodationServiceClient accommodationServiceClient;
    private final TransportationServiceClient transportationServiceClient;
    private final LocalRecommendationServiceClient localRecommendationServiceClient;
    private final ExecutorService executor;

    public TripPlan getTripPlan(String airportCode){
        var events = this.executor.submit(()-> this.eventServiceClient.getEvents(airportCode));
        var weather = this.executor.submit(()-> this.weatherServiceClient.getWeather(airportCode));
        var accommodations = this.executor.submit(()-> this.accommodationServiceClient.getAccommodations(airportCode));
        var traportation = this.executor.submit(()-> this.transportationServiceClient.getTransportation(airportCode));
        var recommendations = this.executor.submit(()-> this.localRecommendationServiceClient.getRecommendations(airportCode));
        return TripPlan.builder()
                .airportCode(airportCode)
                .accommodations(getOrElse(accommodations, Collections.emptyList()))
                .weather(getOrElse(weather, null))
                .events(getOrElse(events, Collections.emptyList()))
                .localRecommendations(getOrElse(recommendations, null))
                .transportation(getOrElse(traportation, null))
                .build();
    }
    private <T> T getOrElse(Future<T> future, T defaultValue){
        try {
            return future.get();
        } catch (Exception e) {
            log.error("error", e);
        }
        return defaultValue;
    }
}
