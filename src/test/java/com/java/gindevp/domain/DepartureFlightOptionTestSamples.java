package com.java.gindevp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class DepartureFlightOptionTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static DepartureFlightOption getDepartureFlightOptionSample1() {
        return new DepartureFlightOption().id(1L);
    }

    public static DepartureFlightOption getDepartureFlightOptionSample2() {
        return new DepartureFlightOption().id(2L);
    }

    public static DepartureFlightOption getDepartureFlightOptionRandomSampleGenerator() {
        return new DepartureFlightOption().id(longCount.incrementAndGet());
    }
}
