package com.emard.tripadvisor.dto;

import lombok.Builder;

@Builder
public record Weather(int temperature,
                      String conditions){
}
