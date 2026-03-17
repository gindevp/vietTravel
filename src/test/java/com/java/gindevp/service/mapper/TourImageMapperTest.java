package com.java.gindevp.service.mapper;

import static com.java.gindevp.domain.TourImageAsserts.*;
import static com.java.gindevp.domain.TourImageTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TourImageMapperTest {

    private TourImageMapper tourImageMapper;

    @BeforeEach
    void setUp() {
        tourImageMapper = new TourImageMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getTourImageSample1();
        var actual = tourImageMapper.toEntity(tourImageMapper.toDto(expected));
        assertTourImageAllPropertiesEquals(expected, actual);
    }
}
