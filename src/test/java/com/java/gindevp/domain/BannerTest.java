package com.java.gindevp.domain;

import static com.java.gindevp.domain.AgencyTestSamples.*;
import static com.java.gindevp.domain.BannerTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class BannerTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Banner.class);
        Banner banner1 = getBannerSample1();
        Banner banner2 = new Banner();
        assertThat(banner1).isNotEqualTo(banner2);

        banner2.setId(banner1.getId());
        assertThat(banner1).isEqualTo(banner2);

        banner2 = getBannerSample2();
        assertThat(banner1).isNotEqualTo(banner2);
    }

    @Test
    void agencyTest() {
        Banner banner = getBannerRandomSampleGenerator();
        Agency agencyBack = getAgencyRandomSampleGenerator();

        banner.setAgency(agencyBack);
        assertThat(banner.getAgency()).isEqualTo(agencyBack);

        banner.agency(null);
        assertThat(banner.getAgency()).isNull();
    }
}
