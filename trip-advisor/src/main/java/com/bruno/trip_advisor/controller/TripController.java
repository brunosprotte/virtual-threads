package com.bruno.trip_advisor.controller;

import com.bruno.trip_advisor.dto.FlightReservationResponse;
import com.bruno.trip_advisor.dto.TripPlan;
import com.bruno.trip_advisor.dto.TripReservationRequest;
import com.bruno.trip_advisor.service.TripPlanService;
import com.bruno.trip_advisor.service.TripReservationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("trip")
@RequiredArgsConstructor
public class TripController {

    private final TripPlanService tripPlanService;
    private final TripReservationService tripReservationService;

    @GetMapping("{airportCode}")
    public TripPlan plan(@PathVariable String airportCode) {
        return this.tripPlanService.getTripPlan(airportCode);
    }

    @PostMapping("reserve")
    public FlightReservationResponse reserveFlight(@RequestBody TripReservationRequest reservationRequest) {
        return this.tripReservationService.reserve(reservationRequest);
    }
}
