package com.java.gindevp.service.mapper;

import static com.java.gindevp.domain.DepartureFlightOptionAsserts.*;
import static com.java.gindevp.domain.DepartureFlightOptionTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DepartureFlightOptionMapperTest {

    private DepartureFlightOptionMapper departureFlightOptionMapper;

    @BeforeEach
    void setUp() {
        departureFlightOptionMapper = new DepartureFlightOptionMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getDepartureFlightOptionSample1();
        var actual = departureFlightOptionMapper.toEntity(departureFlightOptionMapper.toDto(expected));
        assertDepartureFlightOptionAllPropertiesEquals(expected, actual);
    }
}
