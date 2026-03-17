package com.java.gindevp.service.mapper;

import static com.java.gindevp.domain.HotelImageAsserts.*;
import static com.java.gindevp.domain.HotelImageTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class HotelImageMapperTest {

    private HotelImageMapper hotelImageMapper;

    @BeforeEach
    void setUp() {
        hotelImageMapper = new HotelImageMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getHotelImageSample1();
        var actual = hotelImageMapper.toEntity(hotelImageMapper.toDto(expected));
        assertHotelImageAllPropertiesEquals(expected, actual);
    }
}
