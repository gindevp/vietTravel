package com.java.gindevp.domain;

import static com.java.gindevp.domain.GroupDiscountRuleTestSamples.*;
import static com.java.gindevp.domain.TourTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class GroupDiscountRuleTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(GroupDiscountRule.class);
        GroupDiscountRule groupDiscountRule1 = getGroupDiscountRuleSample1();
        GroupDiscountRule groupDiscountRule2 = new GroupDiscountRule();
        assertThat(groupDiscountRule1).isNotEqualTo(groupDiscountRule2);

        groupDiscountRule2.setId(groupDiscountRule1.getId());
        assertThat(groupDiscountRule1).isEqualTo(groupDiscountRule2);

        groupDiscountRule2 = getGroupDiscountRuleSample2();
        assertThat(groupDiscountRule1).isNotEqualTo(groupDiscountRule2);
    }

    @Test
    void tourTest() {
        GroupDiscountRule groupDiscountRule = getGroupDiscountRuleRandomSampleGenerator();
        Tour tourBack = getTourRandomSampleGenerator();

        groupDiscountRule.setTour(tourBack);
        assertThat(groupDiscountRule.getTour()).isEqualTo(tourBack);

        groupDiscountRule.tour(null);
        assertThat(groupDiscountRule.getTour()).isNull();
    }
}
