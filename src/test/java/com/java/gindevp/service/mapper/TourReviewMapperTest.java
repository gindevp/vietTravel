package com.java.gindevp.service.mapper;

import static com.java.gindevp.domain.TourReviewAsserts.*;
import static com.java.gindevp.domain.TourReviewTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TourReviewMapperTest {

    private TourReviewMapper tourReviewMapper;

    @BeforeEach
    void setUp() {
        tourReviewMapper = new TourReviewMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getTourReviewSample1();
        var actual = tourReviewMapper.toEntity(tourReviewMapper.toDto(expected));
        assertTourReviewAllPropertiesEquals(expected, actual);
    }
}
