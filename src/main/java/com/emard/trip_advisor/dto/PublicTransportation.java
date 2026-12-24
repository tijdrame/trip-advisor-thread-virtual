package com.emard.trip_advisor.dto;

import lombok.Builder;

@Builder
public record PublicTransportation(String type,
                                   double price) {
}
