package com.java.gindevp.service.mapper;

import static com.java.gindevp.domain.ContactRequestAsserts.*;
import static com.java.gindevp.domain.ContactRequestTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContactRequestMapperTest {

    private ContactRequestMapper contactRequestMapper;

    @BeforeEach
    void setUp() {
        contactRequestMapper = new ContactRequestMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getContactRequestSample1();
        var actual = contactRequestMapper.toEntity(contactRequestMapper.toDto(expected));
        assertContactRequestAllPropertiesEquals(expected, actual);
    }
}
