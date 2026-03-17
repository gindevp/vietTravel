package com.java.gindevp.service.mapper;

import static com.java.gindevp.domain.BookingStatusHistoryAsserts.*;
import static com.java.gindevp.domain.BookingStatusHistoryTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BookingStatusHistoryMapperTest {

    private BookingStatusHistoryMapper bookingStatusHistoryMapper;

    @BeforeEach
    void setUp() {
        bookingStatusHistoryMapper = new BookingStatusHistoryMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getBookingStatusHistorySample1();
        var actual = bookingStatusHistoryMapper.toEntity(bookingStatusHistoryMapper.toDto(expected));
        assertBookingStatusHistoryAllPropertiesEquals(expected, actual);
    }
}
