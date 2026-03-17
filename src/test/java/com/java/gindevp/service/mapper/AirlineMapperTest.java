package com.java.gindevp.service.mapper;

import static com.java.gindevp.domain.AirlineAsserts.*;
import static com.java.gindevp.domain.AirlineTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AirlineMapperTest {

    private AirlineMapper airlineMapper;

    @BeforeEach
    void setUp() {
        airlineMapper = new AirlineMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getAirlineSample1();
        var actual = airlineMapper.toEntity(airlineMapper.toDto(expected));
        assertAirlineAllPropertiesEquals(expected, actual);
    }
}
