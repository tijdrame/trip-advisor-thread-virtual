package com.emard.tripadvisor.controller;

import com.emard.tripadvisor.dto.FlightReservationResponse;
import com.emard.tripadvisor.dto.TripPlan;
import com.emard.tripadvisor.dto.TripReservationRequest;
import com.emard.tripadvisor.service.TripPlanSansThreadService;
import com.emard.tripadvisor.service.TripPlanService;
import com.emard.tripadvisor.service.TripReservationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("trip")
public class TripController {

    private final TripPlanService planService;
    private final TripReservationService reservationService;
    private final TripPlanSansThreadService tripPlanSansThreadService;


    //environ 1s
    @GetMapping("{airportCode}")
    public ResponseEntity<TripPlan> planTrip(@PathVariable String airportCode){
        log.info("airport code: {}, is Virtual: {}", airportCode, Thread.currentThread().isVirtual());
        return ResponseEntity.ok(this.planService.getTripPlan(airportCode)) ;
    }

    @PostMapping("reserve")
    public ResponseEntity<FlightReservationResponse>  reserveFlight(@RequestBody TripReservationRequest request){
        return ResponseEntity.ok().body(this.reservationService.reserve(request));
    }
//sans virtual thread environ 5 secondes (1sec pour chaque appel on en a 5)
    @GetMapping("2/{airportCode}")
    public ResponseEntity<TripPlan> planTrip2(@PathVariable String airportCode){
        log.info("airport code: {}, is Virtual: {}", airportCode, Thread.currentThread().isVirtual());
        return ResponseEntity.ok(this.tripPlanSansThreadService.getTripPlan(airportCode)) ;
    }

}