package com.java.gindevp.service.mapper;

import static com.java.gindevp.domain.FlightAsserts.*;
import static com.java.gindevp.domain.FlightTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FlightMapperTest {

    private FlightMapper flightMapper;

    @BeforeEach
    void setUp() {
        flightMapper = new FlightMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getFlightSample1();
        var actual = flightMapper.toEntity(flightMapper.toDto(expected));
        assertFlightAllPropertiesEquals(expected, actual);
    }
}
