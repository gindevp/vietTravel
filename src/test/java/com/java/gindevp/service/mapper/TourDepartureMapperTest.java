package com.java.gindevp.service.mapper;

import static com.java.gindevp.domain.TourDepartureAsserts.*;
import static com.java.gindevp.domain.TourDepartureTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TourDepartureMapperTest {

    private TourDepartureMapper tourDepartureMapper;

    @BeforeEach
    void setUp() {
        tourDepartureMapper = new TourDepartureMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getTourDepartureSample1();
        var actual = tourDepartureMapper.toEntity(tourDepartureMapper.toDto(expected));
        assertTourDepartureAllPropertiesEquals(expected, actual);
    }
}
