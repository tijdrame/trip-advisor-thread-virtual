package com.emard.tripadvisor.service;

import com.emard.tripadvisor.client.*;
import com.emard.tripadvisor.dto.TripPlan;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;

@RequiredArgsConstructor
@Service

public class TripPlanSansThreadService {
    private final EventServiceClient eventServiceClient;
    private final WeatherServiceClient weatherServiceClient;
    private final AccommodationServiceClient accommodationServiceClient;
    private final TransportationServiceClient transportationServiceClient;
    private final LocalRecommendationServiceClient localRecommendationServiceClient;

    public TripPlan getTripPlan(String airportCode){
        var events = this.eventServiceClient.getEvents(airportCode);
        var weather = this.weatherServiceClient.getWeather(airportCode);
        var accommodations = this.accommodationServiceClient.getAccommodations(airportCode);
        var traportation = this.transportationServiceClient.getTransportation(airportCode);
        var recommendations = this.localRecommendationServiceClient.getRecommendations(airportCode);
        return TripPlan.builder()
                .airportCode(airportCode)
                .accommodations(accommodations!=null?accommodations: Collections.emptyList())
                .weather(weather)
                .events(events!=null?events:Collections.emptyList())
                .localRecommendations(recommendations)
                .transportation(traportation)
                .build();
    }

}
