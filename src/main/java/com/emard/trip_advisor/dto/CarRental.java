package com.emard.trip_advisor.dto;

import lombok.Builder;

@Builder
public record CarRental(String agency,
                        int price) {
}
