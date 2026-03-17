package com.java.gindevp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class FlightTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Flight getFlightSample1() {
        return new Flight().id(1L).flightNumber("flightNumber1").departureAirport("departureAirport1").arrivalAirport("arrivalAirport1");
    }

    public static Flight getFlightSample2() {
        return new Flight().id(2L).flightNumber("flightNumber2").departureAirport("departureAirport2").arrivalAirport("arrivalAirport2");
    }

    public static Flight getFlightRandomSampleGenerator() {
        return new Flight()
            .id(longCount.incrementAndGet())
            .flightNumber(UUID.randomUUID().toString())
            .departureAirport(UUID.randomUUID().toString())
            .arrivalAirport(UUID.randomUUID().toString());
    }
}
