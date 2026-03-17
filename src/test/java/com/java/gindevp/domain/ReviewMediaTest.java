package com.java.gindevp.domain;

import static com.java.gindevp.domain.ReviewMediaTestSamples.*;
import static com.java.gindevp.domain.TourReviewTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ReviewMediaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ReviewMedia.class);
        ReviewMedia reviewMedia1 = getReviewMediaSample1();
        ReviewMedia reviewMedia2 = new ReviewMedia();
        assertThat(reviewMedia1).isNotEqualTo(reviewMedia2);

        reviewMedia2.setId(reviewMedia1.getId());
        assertThat(reviewMedia1).isEqualTo(reviewMedia2);

        reviewMedia2 = getReviewMediaSample2();
        assertThat(reviewMedia1).isNotEqualTo(reviewMedia2);
    }

    @Test
    void reviewTest() {
        ReviewMedia reviewMedia = getReviewMediaRandomSampleGenerator();
        TourReview tourReviewBack = getTourReviewRandomSampleGenerator();

        reviewMedia.setReview(tourReviewBack);
        assertThat(reviewMedia.getReview()).isEqualTo(tourReviewBack);

        reviewMedia.review(null);
        assertThat(reviewMedia.getReview()).isNull();
    }
}
