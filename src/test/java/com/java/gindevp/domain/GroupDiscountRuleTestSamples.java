package com.java.gindevp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class GroupDiscountRuleTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static GroupDiscountRule getGroupDiscountRuleSample1() {
        return new GroupDiscountRule().id(1L).minGuests(1).maxGuests(1);
    }

    public static GroupDiscountRule getGroupDiscountRuleSample2() {
        return new GroupDiscountRule().id(2L).minGuests(2).maxGuests(2);
    }

    public static GroupDiscountRule getGroupDiscountRuleRandomSampleGenerator() {
        return new GroupDiscountRule()
            .id(longCount.incrementAndGet())
            .minGuests(intCount.incrementAndGet())
            .maxGuests(intCount.incrementAndGet());
    }
}
