package com.java.gindevp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class GroupDiscountRuleDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(GroupDiscountRuleDTO.class);
        GroupDiscountRuleDTO groupDiscountRuleDTO1 = new GroupDiscountRuleDTO();
        groupDiscountRuleDTO1.setId(1L);
        GroupDiscountRuleDTO groupDiscountRuleDTO2 = new GroupDiscountRuleDTO();
        assertThat(groupDiscountRuleDTO1).isNotEqualTo(groupDiscountRuleDTO2);
        groupDiscountRuleDTO2.setId(groupDiscountRuleDTO1.getId());
        assertThat(groupDiscountRuleDTO1).isEqualTo(groupDiscountRuleDTO2);
        groupDiscountRuleDTO2.setId(2L);
        assertThat(groupDiscountRuleDTO1).isNotEqualTo(groupDiscountRuleDTO2);
        groupDiscountRuleDTO1.setId(null);
        assertThat(groupDiscountRuleDTO1).isNotEqualTo(groupDiscountRuleDTO2);
    }
}
