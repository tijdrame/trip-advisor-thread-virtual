package com.emard.trip_advisor.dto;

import lombok.Builder;

import java.time.LocalDate;
import java.util.UUID;

@Builder
public record FlightReservationResponse(UUID reservationId,
                                        String departure,
                                        String arrival,
                                        String flightNumber,
                                        LocalDate tripDate,
                                        int price) {
}
