package com.emard.trip_advisor.dto;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record Event(String name,
                    String description,
                    LocalDate date) {
}
