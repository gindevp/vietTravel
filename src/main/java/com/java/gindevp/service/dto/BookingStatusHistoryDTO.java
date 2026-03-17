package com.java.gindevp.service.dto;

import com.java.gindevp.domain.enumeration.BookingStatus;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.java.gindevp.domain.BookingStatusHistory} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class BookingStatusHistoryDTO implements Serializable {

    private Long id;

    @NotNull
    private BookingStatus fromStatus;

    @NotNull
    private BookingStatus toStatus;

    @NotNull
    private Instant changedAt;

    @Size(max = 1000)
    private String note;

    @NotNull
    private BookingDTO booking;

    private UserDTO changedBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BookingStatus getFromStatus() {
        return fromStatus;
    }

    public void setFromStatus(BookingStatus fromStatus) {
        this.fromStatus = fromStatus;
    }

    public BookingStatus getToStatus() {
        return toStatus;
    }

    public void setToStatus(BookingStatus toStatus) {
        this.toStatus = toStatus;
    }

    public Instant getChangedAt() {
        return changedAt;
    }

    public void setChangedAt(Instant changedAt) {
        this.changedAt = changedAt;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public BookingDTO getBooking() {
        return booking;
    }

    public void setBooking(BookingDTO booking) {
        this.booking = booking;
    }

    public UserDTO getChangedBy() {
        return changedBy;
    }

    public void setChangedBy(UserDTO changedBy) {
        this.changedBy = changedBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BookingStatusHistoryDTO)) {
            return false;
        }

        BookingStatusHistoryDTO bookingStatusHistoryDTO = (BookingStatusHistoryDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, bookingStatusHistoryDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "BookingStatusHistoryDTO{" +
            "id=" + getId() +
            ", fromStatus='" + getFromStatus() + "'" +
            ", toStatus='" + getToStatus() + "'" +
            ", changedAt='" + getChangedAt() + "'" +
            ", note='" + getNote() + "'" +
            ", booking=" + getBooking() +
            ", changedBy=" + getChangedBy() +
            "}";
    }
}
