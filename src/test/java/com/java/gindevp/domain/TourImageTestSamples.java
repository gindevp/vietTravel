package com.java.gindevp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class TourImageTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static TourImage getTourImageSample1() {
        return new TourImage().id(1L).caption("caption1").sortOrder(1);
    }

    public static TourImage getTourImageSample2() {
        return new TourImage().id(2L).caption("caption2").sortOrder(2);
    }

    public static TourImage getTourImageRandomSampleGenerator() {
        return new TourImage().id(longCount.incrementAndGet()).caption(UUID.randomUUID().toString()).sortOrder(intCount.incrementAndGet());
    }
}
