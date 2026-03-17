package com.java.gindevp.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.java.gindevp.domain.TourReview} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TourReviewDTO implements Serializable {

    private Long id;

    @NotNull
    @Min(value = 1)
    @Max(value = 5)
    private Integer rating;

    @Size(max = 255)
    private String title;

    @Lob
    private String content;

    @Lob
    private String replyContent;

    @NotNull
    private Instant reviewedAt;

    private Instant repliedAt;

    @NotNull
    private BookingDTO booking;

    @NotNull
    private TourDTO tour;

    @NotNull
    private UserDTO reviewer;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getReplyContent() {
        return replyContent;
    }

    public void setReplyContent(String replyContent) {
        this.replyContent = replyContent;
    }

    public Instant getReviewedAt() {
        return reviewedAt;
    }

    public void setReviewedAt(Instant reviewedAt) {
        this.reviewedAt = reviewedAt;
    }

    public Instant getRepliedAt() {
        return repliedAt;
    }

    public void setRepliedAt(Instant repliedAt) {
        this.repliedAt = repliedAt;
    }

    public BookingDTO getBooking() {
        return booking;
    }

    public void setBooking(BookingDTO booking) {
        this.booking = booking;
    }

    public TourDTO getTour() {
        return tour;
    }

    public void setTour(TourDTO tour) {
        this.tour = tour;
    }

    public UserDTO getReviewer() {
        return reviewer;
    }

    public void setReviewer(UserDTO reviewer) {
        this.reviewer = reviewer;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TourReviewDTO)) {
            return false;
        }

        TourReviewDTO tourReviewDTO = (TourReviewDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, tourReviewDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TourReviewDTO{" +
            "id=" + getId() +
            ", rating=" + getRating() +
            ", title='" + getTitle() + "'" +
            ", content='" + getContent() + "'" +
            ", replyContent='" + getReplyContent() + "'" +
            ", reviewedAt='" + getReviewedAt() + "'" +
            ", repliedAt='" + getRepliedAt() + "'" +
            ", booking=" + getBooking() +
            ", tour=" + getTour() +
            ", reviewer=" + getReviewer() +
            "}";
    }
}
