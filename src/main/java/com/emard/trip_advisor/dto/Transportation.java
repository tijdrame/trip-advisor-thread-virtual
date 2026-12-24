package com.emard.trip_advisor.dto;

import lombok.Builder;

import java.util.List;

@Builder
public record Transportation(List<CarRental> carRentals,
                             List<PublicTransportation> publicTransportations) {
}
