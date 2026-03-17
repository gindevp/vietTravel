package com.java.gindevp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.java.gindevp.domain.enumeration.DepartureStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * A TourDeparture.
 */
@Entity
@Table(name = "tour_departure")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TourDeparture implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "departure_date", nullable = false)
    private LocalDate departureDate;

    @NotNull
    @Column(name = "return_date", nullable = false)
    private LocalDate returnDate;

    @NotNull
    @Min(value = 1)
    @Column(name = "capacity", nullable = false)
    private Integer capacity;

    @NotNull
    @Min(value = 0)
    @Column(name = "booked_seats", nullable = false)
    private Integer bookedSeats;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private DepartureStatus status;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "agency", "createdBy" }, allowSetters = true)
    private Tour tour;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TourDeparture id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDepartureDate() {
        return this.departureDate;
    }

    public TourDeparture departureDate(LocalDate departureDate) {
        this.setDepartureDate(departureDate);
        return this;
    }

    public void setDepartureDate(LocalDate departureDate) {
        this.departureDate = departureDate;
    }

    public LocalDate getReturnDate() {
        return this.returnDate;
    }

    public TourDeparture returnDate(LocalDate returnDate) {
        this.setReturnDate(returnDate);
        return this;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public Integer getCapacity() {
        return this.capacity;
    }

    public TourDeparture capacity(Integer capacity) {
        this.setCapacity(capacity);
        return this;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Integer getBookedSeats() {
        return this.bookedSeats;
    }

    public TourDeparture bookedSeats(Integer bookedSeats) {
        this.setBookedSeats(bookedSeats);
        return this;
    }

    public void setBookedSeats(Integer bookedSeats) {
        this.bookedSeats = bookedSeats;
    }

    public DepartureStatus getStatus() {
        return this.status;
    }

    public TourDeparture status(DepartureStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(DepartureStatus status) {
        this.status = status;
    }

    public Tour getTour() {
        return this.tour;
    }

    public void setTour(Tour tour) {
        this.tour = tour;
    }

    public TourDeparture tour(Tour tour) {
        this.setTour(tour);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TourDeparture)) {
            return false;
        }
        return getId() != null && getId().equals(((TourDeparture) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TourDeparture{" +
            "id=" + getId() +
            ", departureDate='" + getDepartureDate() + "'" +
            ", returnDate='" + getReturnDate() + "'" +
            ", capacity=" + getCapacity() +
            ", bookedSeats=" + getBookedSeats() +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
