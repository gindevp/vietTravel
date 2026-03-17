package com.java.gindevp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class TourTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Tour getTourSample1() {
        return new Tour()
            .id(1L)
            .name("name1")
            .tourCode("tourCode1")
            .durationDays(1)
            .durationNights(1)
            .departurePoint("departurePoint1")
            .destination("destination1")
            .contactOnlyAbove(1);
    }

    public static Tour getTourSample2() {
        return new Tour()
            .id(2L)
            .name("name2")
            .tourCode("tourCode2")
            .durationDays(2)
            .durationNights(2)
            .departurePoint("departurePoint2")
            .destination("destination2")
            .contactOnlyAbove(2);
    }

    public static Tour getTourRandomSampleGenerator() {
        return new Tour()
            .id(longCount.incrementAndGet())
            .name(UUID.randomUUID().toString())
            .tourCode(UUID.randomUUID().toString())
            .durationDays(intCount.incrementAndGet())
            .durationNights(intCount.incrementAndGet())
            .departurePoint(UUID.randomUUID().toString())
            .destination(UUID.randomUUID().toString())
            .contactOnlyAbove(intCount.incrementAndGet());
    }
}
