package com.emard.tripadvisor.dto;

import lombok.Builder;

@Builder
public record PublicTransportation(String type,
                                   double price) {
}
