package com.java.gindevp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DepartureFlightOptionDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DepartureFlightOptionDTO.class);
        DepartureFlightOptionDTO departureFlightOptionDTO1 = new DepartureFlightOptionDTO();
        departureFlightOptionDTO1.setId(1L);
        DepartureFlightOptionDTO departureFlightOptionDTO2 = new DepartureFlightOptionDTO();
        assertThat(departureFlightOptionDTO1).isNotEqualTo(departureFlightOptionDTO2);
        departureFlightOptionDTO2.setId(departureFlightOptionDTO1.getId());
        assertThat(departureFlightOptionDTO1).isEqualTo(departureFlightOptionDTO2);
        departureFlightOptionDTO2.setId(2L);
        assertThat(departureFlightOptionDTO1).isNotEqualTo(departureFlightOptionDTO2);
        departureFlightOptionDTO1.setId(null);
        assertThat(departureFlightOptionDTO1).isNotEqualTo(departureFlightOptionDTO2);
    }
}
