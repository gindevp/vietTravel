package com.java.gindevp.service.mapper;

import static com.java.gindevp.domain.ReviewMediaAsserts.*;
import static com.java.gindevp.domain.ReviewMediaTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ReviewMediaMapperTest {

    private ReviewMediaMapper reviewMediaMapper;

    @BeforeEach
    void setUp() {
        reviewMediaMapper = new ReviewMediaMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getReviewMediaSample1();
        var actual = reviewMediaMapper.toEntity(reviewMediaMapper.toDto(expected));
        assertReviewMediaAllPropertiesEquals(expected, actual);
    }
}
