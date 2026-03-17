package com.java.gindevp.service.mapper;

import static com.java.gindevp.domain.CustomerProfileAsserts.*;
import static com.java.gindevp.domain.CustomerProfileTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CustomerProfileMapperTest {

    private CustomerProfileMapper customerProfileMapper;

    @BeforeEach
    void setUp() {
        customerProfileMapper = new CustomerProfileMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getCustomerProfileSample1();
        var actual = customerProfileMapper.toEntity(customerProfileMapper.toDto(expected));
        assertCustomerProfileAllPropertiesEquals(expected, actual);
    }
}
