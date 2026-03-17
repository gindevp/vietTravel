package com.java.gindevp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ReviewMediaDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ReviewMediaDTO.class);
        ReviewMediaDTO reviewMediaDTO1 = new ReviewMediaDTO();
        reviewMediaDTO1.setId(1L);
        ReviewMediaDTO reviewMediaDTO2 = new ReviewMediaDTO();
        assertThat(reviewMediaDTO1).isNotEqualTo(reviewMediaDTO2);
        reviewMediaDTO2.setId(reviewMediaDTO1.getId());
        assertThat(reviewMediaDTO1).isEqualTo(reviewMediaDTO2);
        reviewMediaDTO2.setId(2L);
        assertThat(reviewMediaDTO1).isNotEqualTo(reviewMediaDTO2);
        reviewMediaDTO1.setId(null);
        assertThat(reviewMediaDTO1).isNotEqualTo(reviewMediaDTO2);
    }
}
