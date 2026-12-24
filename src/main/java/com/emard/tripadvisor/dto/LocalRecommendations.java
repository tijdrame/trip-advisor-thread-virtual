package com.emard.tripadvisor.dto;

import lombok.Builder;

import java.util.List;

@Builder
public record LocalRecommendations(List<String> restaurants,
                                   List<String> sightseeing) {
}
