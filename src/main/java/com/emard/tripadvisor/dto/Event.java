package com.emard.tripadvisor.dto;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record Event(String name,
                    String description,
                    LocalDate date) {
}
