package com.java.gindevp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AirlineTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Airline getAirlineSample1() {
        return new Airline().id(1L).code("code1").name("name1").country("country1");
    }

    public static Airline getAirlineSample2() {
        return new Airline().id(2L).code("code2").name("name2").country("country2");
    }

    public static Airline getAirlineRandomSampleGenerator() {
        return new Airline()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .name(UUID.randomUUID().toString())
            .country(UUID.randomUUID().toString());
    }
}
