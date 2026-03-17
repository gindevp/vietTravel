package com.java.gindevp.service.mapper;

import static com.java.gindevp.domain.BannerAsserts.*;
import static com.java.gindevp.domain.BannerTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BannerMapperTest {

    private BannerMapper bannerMapper;

    @BeforeEach
    void setUp() {
        bannerMapper = new BannerMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getBannerSample1();
        var actual = bannerMapper.toEntity(bannerMapper.toDto(expected));
        assertBannerAllPropertiesEquals(expected, actual);
    }
}
