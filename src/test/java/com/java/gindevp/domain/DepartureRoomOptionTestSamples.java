package com.java.gindevp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class DepartureRoomOptionTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static DepartureRoomOption getDepartureRoomOptionSample1() {
        return new DepartureRoomOption().id(1L);
    }

    public static DepartureRoomOption getDepartureRoomOptionSample2() {
        return new DepartureRoomOption().id(2L);
    }

    public static DepartureRoomOption getDepartureRoomOptionRandomSampleGenerator() {
        return new DepartureRoomOption().id(longCount.incrementAndGet());
    }
}
