package com.java.gindevp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.java.gindevp.domain.enumeration.BookingStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;

/**
 * A BookingStatusHistory.
 */
@Entity
@Table(name = "booking_status_history")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class BookingStatusHistory implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "from_status", nullable = false)
    private BookingStatus fromStatus;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "to_status", nullable = false)
    private BookingStatus toStatus;

    @NotNull
    @Column(name = "changed_at", nullable = false)
    private Instant changedAt;

    @Size(max = 1000)
    @Column(name = "note", length = 1000)
    private String note;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(
        value = { "customer", "tour", "departure", "selectedDepartureFlightOption", "selectedDepartureRoomOption", "tourReview" },
        allowSetters = true
    )
    private Booking booking;

    @ManyToOne(fetch = FetchType.LAZY)
    private User changedBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public BookingStatusHistory id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BookingStatus getFromStatus() {
        return this.fromStatus;
    }

    public BookingStatusHistory fromStatus(BookingStatus fromStatus) {
        this.setFromStatus(fromStatus);
        return this;
    }

    public void setFromStatus(BookingStatus fromStatus) {
        this.fromStatus = fromStatus;
    }

    public BookingStatus getToStatus() {
        return this.toStatus;
    }

    public BookingStatusHistory toStatus(BookingStatus toStatus) {
        this.setToStatus(toStatus);
        return this;
    }

    public void setToStatus(BookingStatus toStatus) {
        this.toStatus = toStatus;
    }

    public Instant getChangedAt() {
        return this.changedAt;
    }

    public BookingStatusHistory changedAt(Instant changedAt) {
        this.setChangedAt(changedAt);
        return this;
    }

    public void setChangedAt(Instant changedAt) {
        this.changedAt = changedAt;
    }

    public String getNote() {
        return this.note;
    }

    public BookingStatusHistory note(String note) {
        this.setNote(note);
        return this;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public Booking getBooking() {
        return this.booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public BookingStatusHistory booking(Booking booking) {
        this.setBooking(booking);
        return this;
    }

    public User getChangedBy() {
        return this.changedBy;
    }

    public void setChangedBy(User user) {
        this.changedBy = user;
    }

    public BookingStatusHistory changedBy(User user) {
        this.setChangedBy(user);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BookingStatusHistory)) {
            return false;
        }
        return getId() != null && getId().equals(((BookingStatusHistory) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "BookingStatusHistory{" +
            "id=" + getId() +
            ", fromStatus='" + getFromStatus() + "'" +
            ", toStatus='" + getToStatus() + "'" +
            ", changedAt='" + getChangedAt() + "'" +
            ", note='" + getNote() + "'" +
            "}";
    }
}
