package com.java.gindevp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class TourItineraryDayTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static TourItineraryDay getTourItineraryDaySample1() {
        return new TourItineraryDay().id(1L).dayNumber(1).title("title1").meals("meals1").accommodation("accommodation1");
    }

    public static TourItineraryDay getTourItineraryDaySample2() {
        return new TourItineraryDay().id(2L).dayNumber(2).title("title2").meals("meals2").accommodation("accommodation2");
    }

    public static TourItineraryDay getTourItineraryDayRandomSampleGenerator() {
        return new TourItineraryDay()
            .id(longCount.incrementAndGet())
            .dayNumber(intCount.incrementAndGet())
            .title(UUID.randomUUID().toString())
            .meals(UUID.randomUUID().toString())
            .accommodation(UUID.randomUUID().toString());
    }
}
