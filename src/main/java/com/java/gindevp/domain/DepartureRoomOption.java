package com.java.gindevp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * A DepartureRoomOption.
 */
@Entity
@Table(name = "departure_room_option")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DepartureRoomOption implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "extra_price", precision = 21, scale = 2, nullable = false)
    private BigDecimal extraPrice;

    @NotNull
    @Column(name = "is_default", nullable = false)
    private Boolean isDefault;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "tour" }, allowSetters = true)
    private TourDeparture departure;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "hotel" }, allowSetters = true)
    private HotelRoom hotelRoom;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public DepartureRoomOption id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getExtraPrice() {
        return this.extraPrice;
    }

    public DepartureRoomOption extraPrice(BigDecimal extraPrice) {
        this.setExtraPrice(extraPrice);
        return this;
    }

    public void setExtraPrice(BigDecimal extraPrice) {
        this.extraPrice = extraPrice;
    }

    public Boolean getIsDefault() {
        return this.isDefault;
    }

    public DepartureRoomOption isDefault(Boolean isDefault) {
        this.setIsDefault(isDefault);
        return this;
    }

    public void setIsDefault(Boolean isDefault) {
        this.isDefault = isDefault;
    }

    public TourDeparture getDeparture() {
        return this.departure;
    }

    public void setDeparture(TourDeparture tourDeparture) {
        this.departure = tourDeparture;
    }

    public DepartureRoomOption departure(TourDeparture tourDeparture) {
        this.setDeparture(tourDeparture);
        return this;
    }

    public HotelRoom getHotelRoom() {
        return this.hotelRoom;
    }

    public void setHotelRoom(HotelRoom hotelRoom) {
        this.hotelRoom = hotelRoom;
    }

    public DepartureRoomOption hotelRoom(HotelRoom hotelRoom) {
        this.setHotelRoom(hotelRoom);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DepartureRoomOption)) {
            return false;
        }
        return getId() != null && getId().equals(((DepartureRoomOption) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DepartureRoomOption{" +
            "id=" + getId() +
            ", extraPrice=" + getExtraPrice() +
            ", isDefault='" + getIsDefault() + "'" +
            "}";
    }
}
