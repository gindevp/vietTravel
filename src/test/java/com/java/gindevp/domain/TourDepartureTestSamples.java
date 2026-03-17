package com.java.gindevp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class TourDepartureTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static TourDeparture getTourDepartureSample1() {
        return new TourDeparture().id(1L).capacity(1).bookedSeats(1);
    }

    public static TourDeparture getTourDepartureSample2() {
        return new TourDeparture().id(2L).capacity(2).bookedSeats(2);
    }

    public static TourDeparture getTourDepartureRandomSampleGenerator() {
        return new TourDeparture()
            .id(longCount.incrementAndGet())
            .capacity(intCount.incrementAndGet())
            .bookedSeats(intCount.incrementAndGet());
    }
}
