package com.bruno.trip_advisor.service;

import com.bruno.trip_advisor.client.FlightReservationServiceClient;
import com.bruno.trip_advisor.client.FlightSearchServiceClient;
import com.bruno.trip_advisor.dto.Flight;
import com.bruno.trip_advisor.dto.FlightReservationRequest;
import com.bruno.trip_advisor.dto.FlightReservationResponse;
import com.bruno.trip_advisor.dto.TripReservationRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.concurrent.ExecutorService;

@Slf4j
@Service
@RequiredArgsConstructor
public class TripReservationService {

    private final FlightSearchServiceClient flightSearchServiceClient;
    private final FlightReservationServiceClient flightReservationServiceClient;

    private final ExecutorService executor;

    public FlightReservationResponse reserve(TripReservationRequest tripReservationRequest) {
        var flights = this.flightSearchServiceClient.getFlights(tripReservationRequest.departure(), tripReservationRequest.arrival());
        var bestDeal = flights.stream().min(Comparator.comparingInt(Flight::price));
        var flight = bestDeal.orElseThrow(() -> new IllegalStateException("no flights found"));

        var reservationRequest = new FlightReservationRequest(tripReservationRequest.departure(), tripReservationRequest.arrival(), flight.flightNumber(), tripReservationRequest.date());
        return this.flightReservationServiceClient.reserve(reservationRequest);
    }
}
