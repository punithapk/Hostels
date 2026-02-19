package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

public class RoomTestSamples {

    private static final Random random = new Random();
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Room getRoomSample1() {
        return new Room().id("id1").roomNumber("roomNumber1").capacity(1).occupied(1).floor(1);
    }

    public static Room getRoomSample2() {
        return new Room().id("id2").roomNumber("roomNumber2").capacity(2).occupied(2).floor(2);
    }

    public static Room getRoomRandomSampleGenerator() {
        return new Room()
            .id(UUID.randomUUID().toString())
            .roomNumber(UUID.randomUUID().toString())
            .capacity(intCount.incrementAndGet())
            .occupied(intCount.incrementAndGet())
            .floor(intCount.incrementAndGet());
    }
}
