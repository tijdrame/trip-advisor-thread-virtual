package com.emard.trip_advisor.dto;

import lombok.Builder;

@Builder
public record Weather(int temperature,
                      String conditions){
}
