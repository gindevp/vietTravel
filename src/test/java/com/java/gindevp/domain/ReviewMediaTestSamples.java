package com.java.gindevp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ReviewMediaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static ReviewMedia getReviewMediaSample1() {
        return new ReviewMedia().id(1L).caption("caption1").sortOrder(1);
    }

    public static ReviewMedia getReviewMediaSample2() {
        return new ReviewMedia().id(2L).caption("caption2").sortOrder(2);
    }

    public static ReviewMedia getReviewMediaRandomSampleGenerator() {
        return new ReviewMedia()
            .id(longCount.incrementAndGet())
            .caption(UUID.randomUUID().toString())
            .sortOrder(intCount.incrementAndGet());
    }
}
