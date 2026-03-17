package com.java.gindevp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AirlineDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AirlineDTO.class);
        AirlineDTO airlineDTO1 = new AirlineDTO();
        airlineDTO1.setId(1L);
        AirlineDTO airlineDTO2 = new AirlineDTO();
        assertThat(airlineDTO1).isNotEqualTo(airlineDTO2);
        airlineDTO2.setId(airlineDTO1.getId());
        assertThat(airlineDTO1).isEqualTo(airlineDTO2);
        airlineDTO2.setId(2L);
        assertThat(airlineDTO1).isNotEqualTo(airlineDTO2);
        airlineDTO1.setId(null);
        assertThat(airlineDTO1).isNotEqualTo(airlineDTO2);
    }
}
