package com.java.gindevp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TourReviewDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TourReviewDTO.class);
        TourReviewDTO tourReviewDTO1 = new TourReviewDTO();
        tourReviewDTO1.setId(1L);
        TourReviewDTO tourReviewDTO2 = new TourReviewDTO();
        assertThat(tourReviewDTO1).isNotEqualTo(tourReviewDTO2);
        tourReviewDTO2.setId(tourReviewDTO1.getId());
        assertThat(tourReviewDTO1).isEqualTo(tourReviewDTO2);
        tourReviewDTO2.setId(2L);
        assertThat(tourReviewDTO1).isNotEqualTo(tourReviewDTO2);
        tourReviewDTO1.setId(null);
        assertThat(tourReviewDTO1).isNotEqualTo(tourReviewDTO2);
    }
}
