package com.emard.tripadvisor.dto;

import lombok.Builder;

@Builder
public record CarRental(String agency,
                        int price) {
}
