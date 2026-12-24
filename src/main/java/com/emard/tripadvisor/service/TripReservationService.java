package com.emard.tripadvisor.service;

import com.emard.tripadvisor.client.FlightReservationServiceClient;
import com.emard.tripadvisor.client.FlightSearchServiceClient;
import com.emard.tripadvisor.dto.Flight;
import com.emard.tripadvisor.dto.FlightReservationRequest;
import com.emard.tripadvisor.dto.FlightReservationResponse;
import com.emard.tripadvisor.dto.TripReservationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;

@RequiredArgsConstructor
@Service
public class TripReservationService {
    private final FlightSearchServiceClient searchServiceClient;
    private final FlightReservationServiceClient reservationServiceClient;

    public FlightReservationResponse reserve(TripReservationRequest request){
        var flights = this.searchServiceClient.getFlights(request.departure(), request.arrival());
        var bestDeal = flights.stream().min(Comparator.comparingInt(Flight::price));
        var flight = bestDeal.orElseThrow(() -> new IllegalStateException("no flights found"));
        var reservationRequest = new FlightReservationRequest(request.departure(),
                request.arrival(), flight.flightNumber(), request.date());
        return this.reservationServiceClient.reserve(reservationRequest);
    }
}
