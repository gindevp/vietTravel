package com.java.gindevp.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * A DTO for the {@link com.java.gindevp.domain.DepartureFlightOption} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DepartureFlightOptionDTO implements Serializable {

    private Long id;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal extraPrice;

    @NotNull
    private Boolean isDefault;

    @NotNull
    private TourDepartureDTO departure;

    @NotNull
    private FlightFareDTO flightFare;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getExtraPrice() {
        return extraPrice;
    }

    public void setExtraPrice(BigDecimal extraPrice) {
        this.extraPrice = extraPrice;
    }

    public Boolean getIsDefault() {
        return isDefault;
    }

    public void setIsDefault(Boolean isDefault) {
        this.isDefault = isDefault;
    }

    public TourDepartureDTO getDeparture() {
        return departure;
    }

    public void setDeparture(TourDepartureDTO departure) {
        this.departure = departure;
    }

    public FlightFareDTO getFlightFare() {
        return flightFare;
    }

    public void setFlightFare(FlightFareDTO flightFare) {
        this.flightFare = flightFare;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DepartureFlightOptionDTO)) {
            return false;
        }

        DepartureFlightOptionDTO departureFlightOptionDTO = (DepartureFlightOptionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, departureFlightOptionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DepartureFlightOptionDTO{" +
            "id=" + getId() +
            ", extraPrice=" + getExtraPrice() +
            ", isDefault='" + getIsDefault() + "'" +
            ", departure=" + getDeparture() +
            ", flightFare=" + getFlightFare() +
            "}";
    }
}
