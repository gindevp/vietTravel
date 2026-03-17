package com.java.gindevp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FlightFareDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(FlightFareDTO.class);
        FlightFareDTO flightFareDTO1 = new FlightFareDTO();
        flightFareDTO1.setId(1L);
        FlightFareDTO flightFareDTO2 = new FlightFareDTO();
        assertThat(flightFareDTO1).isNotEqualTo(flightFareDTO2);
        flightFareDTO2.setId(flightFareDTO1.getId());
        assertThat(flightFareDTO1).isEqualTo(flightFareDTO2);
        flightFareDTO2.setId(2L);
        assertThat(flightFareDTO1).isNotEqualTo(flightFareDTO2);
        flightFareDTO1.setId(null);
        assertThat(flightFareDTO1).isNotEqualTo(flightFareDTO2);
    }
}
