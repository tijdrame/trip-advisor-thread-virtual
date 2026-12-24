package com.emard.trip_advisor.dto;

import lombok.Builder;

import java.util.List;

@Builder
public record LocalRecommendations(List<String> restaurants,
                                   List<String> sightseeing) {
}
