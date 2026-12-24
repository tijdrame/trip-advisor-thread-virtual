package com.emard.trip_advisor.dto;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record TripReservationRequest(String departure,
                                     String arrival,
                                     LocalDate date) {
}
