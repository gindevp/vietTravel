package com.java.gindevp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.java.gindevp.domain.enumeration.FlightStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;

/**
 * A Flight.
 */
@Entity
@Table(name = "flight")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Flight implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 30)
    @Column(name = "flight_number", length = 30, nullable = false)
    private String flightNumber;

    @NotNull
    @Size(max = 255)
    @Column(name = "departure_airport", length = 255, nullable = false)
    private String departureAirport;

    @NotNull
    @Size(max = 255)
    @Column(name = "arrival_airport", length = 255, nullable = false)
    private String arrivalAirport;

    @NotNull
    @Column(name = "departure_time", nullable = false)
    private Instant departureTime;

    @NotNull
    @Column(name = "arrival_time", nullable = false)
    private Instant arrivalTime;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private FlightStatus status;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "agency" }, allowSetters = true)
    private Airline airline;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Flight id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFlightNumber() {
        return this.flightNumber;
    }

    public Flight flightNumber(String flightNumber) {
        this.setFlightNumber(flightNumber);
        return this;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getDepartureAirport() {
        return this.departureAirport;
    }

    public Flight departureAirport(String departureAirport) {
        this.setDepartureAirport(departureAirport);
        return this;
    }

    public void setDepartureAirport(String departureAirport) {
        this.departureAirport = departureAirport;
    }

    public String getArrivalAirport() {
        return this.arrivalAirport;
    }

    public Flight arrivalAirport(String arrivalAirport) {
        this.setArrivalAirport(arrivalAirport);
        return this;
    }

    public void setArrivalAirport(String arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }

    public Instant getDepartureTime() {
        return this.departureTime;
    }

    public Flight departureTime(Instant departureTime) {
        this.setDepartureTime(departureTime);
        return this;
    }

    public void setDepartureTime(Instant departureTime) {
        this.departureTime = departureTime;
    }

    public Instant getArrivalTime() {
        return this.arrivalTime;
    }

    public Flight arrivalTime(Instant arrivalTime) {
        this.setArrivalTime(arrivalTime);
        return this;
    }

    public void setArrivalTime(Instant arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public FlightStatus getStatus() {
        return this.status;
    }

    public Flight status(FlightStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(FlightStatus status) {
        this.status = status;
    }

    public Airline getAirline() {
        return this.airline;
    }

    public void setAirline(Airline airline) {
        this.airline = airline;
    }

    public Flight airline(Airline airline) {
        this.setAirline(airline);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Flight)) {
            return false;
        }
        return getId() != null && getId().equals(((Flight) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Flight{" +
            "id=" + getId() +
            ", flightNumber='" + getFlightNumber() + "'" +
            ", departureAirport='" + getDepartureAirport() + "'" +
            ", arrivalAirport='" + getArrivalAirport() + "'" +
            ", departureTime='" + getDepartureTime() + "'" +
            ", arrivalTime='" + getArrivalTime() + "'" +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
