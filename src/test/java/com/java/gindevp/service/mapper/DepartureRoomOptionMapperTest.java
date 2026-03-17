package com.java.gindevp.service.mapper;

import static com.java.gindevp.domain.DepartureRoomOptionAsserts.*;
import static com.java.gindevp.domain.DepartureRoomOptionTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DepartureRoomOptionMapperTest {

    private DepartureRoomOptionMapper departureRoomOptionMapper;

    @BeforeEach
    void setUp() {
        departureRoomOptionMapper = new DepartureRoomOptionMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getDepartureRoomOptionSample1();
        var actual = departureRoomOptionMapper.toEntity(departureRoomOptionMapper.toDto(expected));
        assertDepartureRoomOptionAllPropertiesEquals(expected, actual);
    }
}
