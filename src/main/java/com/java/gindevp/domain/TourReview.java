package com.java.gindevp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;

/**
 * A TourReview.
 */
@Entity
@Table(name = "tour_review")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TourReview implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Min(value = 1)
    @Max(value = 5)
    @Column(name = "rating", nullable = false)
    private Integer rating;

    @Size(max = 255)
    @Column(name = "title", length = 255)
    private String title;

    @Lob
    @Column(name = "content")
    private String content;

    @Lob
    @Column(name = "reply_content")
    private String replyContent;

    @NotNull
    @Column(name = "reviewed_at", nullable = false)
    private Instant reviewedAt;

    @Column(name = "replied_at")
    private Instant repliedAt;

    @JsonIgnoreProperties(
        value = { "customer", "tour", "departure", "selectedDepartureFlightOption", "selectedDepartureRoomOption", "tourReview" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @NotNull
    @JoinColumn(unique = true)
    private Booking booking;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "agency", "createdBy" }, allowSetters = true)
    private Tour tour;

    @ManyToOne(optional = false)
    @NotNull
    private User reviewer;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TourReview id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getRating() {
        return this.rating;
    }

    public TourReview rating(Integer rating) {
        this.setRating(rating);
        return this;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public String getTitle() {
        return this.title;
    }

    public TourReview title(String title) {
        this.setTitle(title);
        return this;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return this.content;
    }

    public TourReview content(String content) {
        this.setContent(content);
        return this;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getReplyContent() {
        return this.replyContent;
    }

    public TourReview replyContent(String replyContent) {
        this.setReplyContent(replyContent);
        return this;
    }

    public void setReplyContent(String replyContent) {
        this.replyContent = replyContent;
    }

    public Instant getReviewedAt() {
        return this.reviewedAt;
    }

    public TourReview reviewedAt(Instant reviewedAt) {
        this.setReviewedAt(reviewedAt);
        return this;
    }

    public void setReviewedAt(Instant reviewedAt) {
        this.reviewedAt = reviewedAt;
    }

    public Instant getRepliedAt() {
        return this.repliedAt;
    }

    public TourReview repliedAt(Instant repliedAt) {
        this.setRepliedAt(repliedAt);
        return this;
    }

    public void setRepliedAt(Instant repliedAt) {
        this.repliedAt = repliedAt;
    }

    public Booking getBooking() {
        return this.booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public TourReview booking(Booking booking) {
        this.setBooking(booking);
        return this;
    }

    public Tour getTour() {
        return this.tour;
    }

    public void setTour(Tour tour) {
        this.tour = tour;
    }

    public TourReview tour(Tour tour) {
        this.setTour(tour);
        return this;
    }

    public User getReviewer() {
        return this.reviewer;
    }

    public void setReviewer(User user) {
        this.reviewer = user;
    }

    public TourReview reviewer(User user) {
        this.setReviewer(user);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TourReview)) {
            return false;
        }
        return getId() != null && getId().equals(((TourReview) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TourReview{" +
            "id=" + getId() +
            ", rating=" + getRating() +
            ", title='" + getTitle() + "'" +
            ", content='" + getContent() + "'" +
            ", replyContent='" + getReplyContent() + "'" +
            ", reviewedAt='" + getReviewedAt() + "'" +
            ", repliedAt='" + getRepliedAt() + "'" +
            "}";
    }
}
