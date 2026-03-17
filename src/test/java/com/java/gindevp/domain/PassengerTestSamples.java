package com.java.gindevp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class PassengerTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Passenger getPassengerSample1() {
        return new Passenger().id(1L).fullName("fullName1").gender("gender1").passportNumber("passportNumber1");
    }

    public static Passenger getPassengerSample2() {
        return new Passenger().id(2L).fullName("fullName2").gender("gender2").passportNumber("passportNumber2");
    }

    public static Passenger getPassengerRandomSampleGenerator() {
        return new Passenger()
            .id(longCount.incrementAndGet())
            .fullName(UUID.randomUUID().toString())
            .gender(UUID.randomUUID().toString())
            .passportNumber(UUID.randomUUID().toString());
    }
}
