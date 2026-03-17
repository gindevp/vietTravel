package com.java.gindevp.service.mapper;

import static com.java.gindevp.domain.TourItineraryDayAsserts.*;
import static com.java.gindevp.domain.TourItineraryDayTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TourItineraryDayMapperTest {

    private TourItineraryDayMapper tourItineraryDayMapper;

    @BeforeEach
    void setUp() {
        tourItineraryDayMapper = new TourItineraryDayMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getTourItineraryDaySample1();
        var actual = tourItineraryDayMapper.toEntity(tourItineraryDayMapper.toDto(expected));
        assertTourItineraryDayAllPropertiesEquals(expected, actual);
    }
}
