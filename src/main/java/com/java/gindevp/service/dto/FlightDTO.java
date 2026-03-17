package com.java.gindevp.service.dto;

import com.java.gindevp.domain.enumeration.FlightStatus;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.java.gindevp.domain.Flight} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FlightDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 30)
    private String flightNumber;

    @NotNull
    @Size(max = 255)
    private String departureAirport;

    @NotNull
    @Size(max = 255)
    private String arrivalAirport;

    @NotNull
    private Instant departureTime;

    @NotNull
    private Instant arrivalTime;

    @NotNull
    private FlightStatus status;

    @NotNull
    private AirlineDTO airline;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getDepartureAirport() {
        return departureAirport;
    }

    public void setDepartureAirport(String departureAirport) {
        this.departureAirport = departureAirport;
    }

    public String getArrivalAirport() {
        return arrivalAirport;
    }

    public void setArrivalAirport(String arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }

    public Instant getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(Instant departureTime) {
        this.departureTime = departureTime;
    }

    public Instant getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(Instant arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public FlightStatus getStatus() {
        return status;
    }

    public void setStatus(FlightStatus status) {
        this.status = status;
    }

    public AirlineDTO getAirline() {
        return airline;
    }

    public void setAirline(AirlineDTO airline) {
        this.airline = airline;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FlightDTO)) {
            return false;
        }

        FlightDTO flightDTO = (FlightDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, flightDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FlightDTO{" +
            "id=" + getId() +
            ", flightNumber='" + getFlightNumber() + "'" +
            ", departureAirport='" + getDepartureAirport() + "'" +
            ", arrivalAirport='" + getArrivalAirport() + "'" +
            ", departureTime='" + getDepartureTime() + "'" +
            ", arrivalTime='" + getArrivalTime() + "'" +
            ", status='" + getStatus() + "'" +
            ", airline=" + getAirline() +
            "}";
    }
}
