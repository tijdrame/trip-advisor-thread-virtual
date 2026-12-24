package com.emard.tripadvisor.dto;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record Flight(String flightNumber,
                     String airline,
                     int price,
                     LocalDate date,
                     int flightDurationInMinutes) {
}
