package com.java.gindevp.service.dto;

import com.java.gindevp.domain.enumeration.CabinClass;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * A DTO for the {@link com.java.gindevp.domain.FlightFare} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FlightFareDTO implements Serializable {

    private Long id;

    @NotNull
    private CabinClass cabinClass;

    @Size(max = 100)
    private String fareName;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal basePrice;

    @Size(max = 255)
    private String baggageInfo;

    @Lob
    private String fareNote;

    @NotNull
    private FlightDTO flight;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CabinClass getCabinClass() {
        return cabinClass;
    }

    public void setCabinClass(CabinClass cabinClass) {
        this.cabinClass = cabinClass;
    }

    public String getFareName() {
        return fareName;
    }

    public void setFareName(String fareName) {
        this.fareName = fareName;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }

    public String getBaggageInfo() {
        return baggageInfo;
    }

    public void setBaggageInfo(String baggageInfo) {
        this.baggageInfo = baggageInfo;
    }

    public String getFareNote() {
        return fareNote;
    }

    public void setFareNote(String fareNote) {
        this.fareNote = fareNote;
    }

    public FlightDTO getFlight() {
        return flight;
    }

    public void setFlight(FlightDTO flight) {
        this.flight = flight;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FlightFareDTO)) {
            return false;
        }

        FlightFareDTO flightFareDTO = (FlightFareDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, flightFareDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FlightFareDTO{" +
            "id=" + getId() +
            ", cabinClass='" + getCabinClass() + "'" +
            ", fareName='" + getFareName() + "'" +
            ", basePrice=" + getBasePrice() +
            ", baggageInfo='" + getBaggageInfo() + "'" +
            ", fareNote='" + getFareNote() + "'" +
            ", flight=" + getFlight() +
            "}";
    }
}
