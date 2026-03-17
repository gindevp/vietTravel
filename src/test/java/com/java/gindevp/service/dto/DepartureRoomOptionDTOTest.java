package com.java.gindevp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DepartureRoomOptionDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DepartureRoomOptionDTO.class);
        DepartureRoomOptionDTO departureRoomOptionDTO1 = new DepartureRoomOptionDTO();
        departureRoomOptionDTO1.setId(1L);
        DepartureRoomOptionDTO departureRoomOptionDTO2 = new DepartureRoomOptionDTO();
        assertThat(departureRoomOptionDTO1).isNotEqualTo(departureRoomOptionDTO2);
        departureRoomOptionDTO2.setId(departureRoomOptionDTO1.getId());
        assertThat(departureRoomOptionDTO1).isEqualTo(departureRoomOptionDTO2);
        departureRoomOptionDTO2.setId(2L);
        assertThat(departureRoomOptionDTO1).isNotEqualTo(departureRoomOptionDTO2);
        departureRoomOptionDTO1.setId(null);
        assertThat(departureRoomOptionDTO1).isNotEqualTo(departureRoomOptionDTO2);
    }
}
