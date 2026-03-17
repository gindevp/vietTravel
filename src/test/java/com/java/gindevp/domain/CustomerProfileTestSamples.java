package com.java.gindevp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class CustomerProfileTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static CustomerProfile getCustomerProfileSample1() {
        return new CustomerProfile().id(1L).fullName("fullName1").phone("phone1").gender("gender1").address("address1");
    }

    public static CustomerProfile getCustomerProfileSample2() {
        return new CustomerProfile().id(2L).fullName("fullName2").phone("phone2").gender("gender2").address("address2");
    }

    public static CustomerProfile getCustomerProfileRandomSampleGenerator() {
        return new CustomerProfile()
            .id(longCount.incrementAndGet())
            .fullName(UUID.randomUUID().toString())
            .phone(UUID.randomUUID().toString())
            .gender(UUID.randomUUID().toString())
            .address(UUID.randomUUID().toString());
    }
}
