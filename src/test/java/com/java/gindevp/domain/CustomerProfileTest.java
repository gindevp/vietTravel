package com.java.gindevp.domain;

import static com.java.gindevp.domain.CustomerProfileTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CustomerProfileTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(CustomerProfile.class);
        CustomerProfile customerProfile1 = getCustomerProfileSample1();
        CustomerProfile customerProfile2 = new CustomerProfile();
        assertThat(customerProfile1).isNotEqualTo(customerProfile2);

        customerProfile2.setId(customerProfile1.getId());
        assertThat(customerProfile1).isEqualTo(customerProfile2);

        customerProfile2 = getCustomerProfileSample2();
        assertThat(customerProfile1).isNotEqualTo(customerProfile2);
    }
}
