package com.java.gindevp.service.dto;

import com.java.gindevp.domain.enumeration.DepartureStatus;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.java.gindevp.domain.TourDeparture} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TourDepartureDTO implements Serializable {

    private Long id;

    @NotNull
    private LocalDate departureDate;

    @NotNull
    private LocalDate returnDate;

    @NotNull
    @Min(value = 1)
    private Integer capacity;

    @NotNull
    @Min(value = 0)
    private Integer bookedSeats;

    @NotNull
    private DepartureStatus status;

    @NotNull
    private TourDTO tour;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(LocalDate departureDate) {
        this.departureDate = departureDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Integer getBookedSeats() {
        return bookedSeats;
    }

    public void setBookedSeats(Integer bookedSeats) {
        this.bookedSeats = bookedSeats;
    }

    public DepartureStatus getStatus() {
        return status;
    }

    public void setStatus(DepartureStatus status) {
        this.status = status;
    }

    public TourDTO getTour() {
        return tour;
    }

    public void setTour(TourDTO tour) {
        this.tour = tour;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TourDepartureDTO)) {
            return false;
        }

        TourDepartureDTO tourDepartureDTO = (TourDepartureDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, tourDepartureDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TourDepartureDTO{" +
            "id=" + getId() +
            ", departureDate='" + getDepartureDate() + "'" +
            ", returnDate='" + getReturnDate() + "'" +
            ", capacity=" + getCapacity() +
            ", bookedSeats=" + getBookedSeats() +
            ", status='" + getStatus() + "'" +
            ", tour=" + getTour() +
            "}";
    }
}
