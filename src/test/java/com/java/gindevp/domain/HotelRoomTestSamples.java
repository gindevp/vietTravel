package com.java.gindevp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class HotelRoomTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static HotelRoom getHotelRoomSample1() {
        return new HotelRoom().id(1L).roomCode("roomCode1").roomName("roomName1").maxGuests(1).totalRooms(1).availableRooms(1);
    }

    public static HotelRoom getHotelRoomSample2() {
        return new HotelRoom().id(2L).roomCode("roomCode2").roomName("roomName2").maxGuests(2).totalRooms(2).availableRooms(2);
    }

    public static HotelRoom getHotelRoomRandomSampleGenerator() {
        return new HotelRoom()
            .id(longCount.incrementAndGet())
            .roomCode(UUID.randomUUID().toString())
            .roomName(UUID.randomUUID().toString())
            .maxGuests(intCount.incrementAndGet())
            .totalRooms(intCount.incrementAndGet())
            .availableRooms(intCount.incrementAndGet());
    }
}
