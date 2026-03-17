package com.java.gindevp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class FlightFareTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static FlightFare getFlightFareSample1() {
        return new FlightFare().id(1L).fareName("fareName1").baggageInfo("baggageInfo1");
    }

    public static FlightFare getFlightFareSample2() {
        return new FlightFare().id(2L).fareName("fareName2").baggageInfo("baggageInfo2");
    }

    public static FlightFare getFlightFareRandomSampleGenerator() {
        return new FlightFare()
            .id(longCount.incrementAndGet())
            .fareName(UUID.randomUUID().toString())
            .baggageInfo(UUID.randomUUID().toString());
    }
}
