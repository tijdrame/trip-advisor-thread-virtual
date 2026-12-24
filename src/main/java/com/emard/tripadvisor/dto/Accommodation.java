package com.emard.tripadvisor.dto;

import lombok.Builder;

@Builder
public record Accommodation(String name,
                            String type,
                            int price,
                            double rating) {
}
