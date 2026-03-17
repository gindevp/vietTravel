package com.java.gindevp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ContactRequestTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static ContactRequest getContactRequestSample1() {
        return new ContactRequest().id(1L).fullName("fullName1").email("email1").phone("phone1").subject("subject1");
    }

    public static ContactRequest getContactRequestSample2() {
        return new ContactRequest().id(2L).fullName("fullName2").email("email2").phone("phone2").subject("subject2");
    }

    public static ContactRequest getContactRequestRandomSampleGenerator() {
        return new ContactRequest()
            .id(longCount.incrementAndGet())
            .fullName(UUID.randomUUID().toString())
            .email(UUID.randomUUID().toString())
            .phone(UUID.randomUUID().toString())
            .subject(UUID.randomUUID().toString());
    }
}
