package com.java.gindevp.service.mapper;

import static com.java.gindevp.domain.GroupDiscountRuleAsserts.*;
import static com.java.gindevp.domain.GroupDiscountRuleTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GroupDiscountRuleMapperTest {

    private GroupDiscountRuleMapper groupDiscountRuleMapper;

    @BeforeEach
    void setUp() {
        groupDiscountRuleMapper = new GroupDiscountRuleMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getGroupDiscountRuleSample1();
        var actual = groupDiscountRuleMapper.toEntity(groupDiscountRuleMapper.toDto(expected));
        assertGroupDiscountRuleAllPropertiesEquals(expected, actual);
    }
}
