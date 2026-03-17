package com.java.gindevp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class TourReviewTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static TourReview getTourReviewSample1() {
        return new TourReview().id(1L).rating(1).title("title1");
    }

    public static TourReview getTourReviewSample2() {
        return new TourReview().id(2L).rating(2).title("title2");
    }

    public static TourReview getTourReviewRandomSampleGenerator() {
        return new TourReview().id(longCount.incrementAndGet()).rating(intCount.incrementAndGet()).title(UUID.randomUUID().toString());
    }
}
