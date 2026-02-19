package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class PaymentTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Payment getPaymentSample1() {
        return new Payment().id("id1").amount(1L).remarks("remarks1");
    }

    public static Payment getPaymentSample2() {
        return new Payment().id("id2").amount(2L).remarks("remarks2");
    }

    public static Payment getPaymentRandomSampleGenerator() {
        return new Payment().id(UUID.randomUUID().toString()).amount(longCount.incrementAndGet()).remarks(UUID.randomUUID().toString());
    }
}
