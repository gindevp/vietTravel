package com.java.gindevp.service.mapper;

import static com.java.gindevp.domain.HotelRoomAsserts.*;
import static com.java.gindevp.domain.HotelRoomTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class HotelRoomMapperTest {

    private HotelRoomMapper hotelRoomMapper;

    @BeforeEach
    void setUp() {
        hotelRoomMapper = new HotelRoomMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getHotelRoomSample1();
        var actual = hotelRoomMapper.toEntity(hotelRoomMapper.toDto(expected));
        assertHotelRoomAllPropertiesEquals(expected, actual);
    }
}
