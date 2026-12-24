package com.emard.trip_advisor.dto;

import lombok.Builder;

@Builder
public record Accommodation(String name,
                            String type,
                            int price,
                            double rating) {
}
