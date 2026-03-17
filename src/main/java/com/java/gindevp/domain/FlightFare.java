package com.java.gindevp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.java.gindevp.domain.enumeration.CabinClass;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * A FlightFare.
 */
@Entity
@Table(name = "flight_fare")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FlightFare implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "cabin_class", nullable = false)
    private CabinClass cabinClass;

    @Size(max = 100)
    @Column(name = "fare_name", length = 100)
    private String fareName;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "base_price", precision = 21, scale = 2, nullable = false)
    private BigDecimal basePrice;

    @Size(max = 255)
    @Column(name = "baggage_info", length = 255)
    private String baggageInfo;

    @Lob
    @Column(name = "fare_note")
    private String fareNote;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "airline" }, allowSetters = true)
    private Flight flight;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public FlightFare id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CabinClass getCabinClass() {
        return this.cabinClass;
    }

    public FlightFare cabinClass(CabinClass cabinClass) {
        this.setCabinClass(cabinClass);
        return this;
    }

    public void setCabinClass(CabinClass cabinClass) {
        this.cabinClass = cabinClass;
    }

    public String getFareName() {
        return this.fareName;
    }

    public FlightFare fareName(String fareName) {
        this.setFareName(fareName);
        return this;
    }

    public void setFareName(String fareName) {
        this.fareName = fareName;
    }

    public BigDecimal getBasePrice() {
        return this.basePrice;
    }

    public FlightFare basePrice(BigDecimal basePrice) {
        this.setBasePrice(basePrice);
        return this;
    }

    public void setBasePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }

    public String getBaggageInfo() {
        return this.baggageInfo;
    }

    public FlightFare baggageInfo(String baggageInfo) {
        this.setBaggageInfo(baggageInfo);
        return this;
    }

    public void setBaggageInfo(String baggageInfo) {
        this.baggageInfo = baggageInfo;
    }

    public String getFareNote() {
        return this.fareNote;
    }

    public FlightFare fareNote(String fareNote) {
        this.setFareNote(fareNote);
        return this;
    }

    public void setFareNote(String fareNote) {
        this.fareNote = fareNote;
    }

    public Flight getFlight() {
        return this.flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public FlightFare flight(Flight flight) {
        this.setFlight(flight);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FlightFare)) {
            return false;
        }
        return getId() != null && getId().equals(((FlightFare) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FlightFare{" +
            "id=" + getId() +
            ", cabinClass='" + getCabinClass() + "'" +
            ", fareName='" + getFareName() + "'" +
            ", basePrice=" + getBasePrice() +
            ", baggageInfo='" + getBaggageInfo() + "'" +
            ", fareNote='" + getFareNote() + "'" +
            "}";
    }
}
