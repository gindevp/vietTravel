package com.java.gindevp.service.mapper;

import static com.java.gindevp.domain.FlightFareAsserts.*;
import static com.java.gindevp.domain.FlightFareTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FlightFareMapperTest {

    private FlightFareMapper flightFareMapper;

    @BeforeEach
    void setUp() {
        flightFareMapper = new FlightFareMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getFlightFareSample1();
        var actual = flightFareMapper.toEntity(flightFareMapper.toDto(expected));
        assertFlightFareAllPropertiesEquals(expected, actual);
    }
}
