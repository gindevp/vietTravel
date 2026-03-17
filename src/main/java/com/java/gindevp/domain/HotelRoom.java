package com.java.gindevp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.java.gindevp.domain.enumeration.RoomTypeCode;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * A HotelRoom.
 */
@Entity
@Table(name = "hotel_room")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class HotelRoom implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Size(max = 30)
    @Column(name = "room_code", length = 30)
    private String roomCode;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "room_type", nullable = false)
    private RoomTypeCode roomType;

    @NotNull
    @Size(max = 255)
    @Column(name = "room_name", length = 255, nullable = false)
    private String roomName;

    @NotNull
    @Min(value = 1)
    @Column(name = "max_guests", nullable = false)
    private Integer maxGuests;

    @Lob
    @Column(name = "amenities")
    private String amenities;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "price_per_night", precision = 21, scale = 2, nullable = false)
    private BigDecimal pricePerNight;

    @NotNull
    @Min(value = 0)
    @Column(name = "total_rooms", nullable = false)
    private Integer totalRooms;

    @NotNull
    @Min(value = 0)
    @Column(name = "available_rooms", nullable = false)
    private Integer availableRooms;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "agency" }, allowSetters = true)
    private Hotel hotel;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public HotelRoom id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoomCode() {
        return this.roomCode;
    }

    public HotelRoom roomCode(String roomCode) {
        this.setRoomCode(roomCode);
        return this;
    }

    public void setRoomCode(String roomCode) {
        this.roomCode = roomCode;
    }

    public RoomTypeCode getRoomType() {
        return this.roomType;
    }

    public HotelRoom roomType(RoomTypeCode roomType) {
        this.setRoomType(roomType);
        return this;
    }

    public void setRoomType(RoomTypeCode roomType) {
        this.roomType = roomType;
    }

    public String getRoomName() {
        return this.roomName;
    }

    public HotelRoom roomName(String roomName) {
        this.setRoomName(roomName);
        return this;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public Integer getMaxGuests() {
        return this.maxGuests;
    }

    public HotelRoom maxGuests(Integer maxGuests) {
        this.setMaxGuests(maxGuests);
        return this;
    }

    public void setMaxGuests(Integer maxGuests) {
        this.maxGuests = maxGuests;
    }

    public String getAmenities() {
        return this.amenities;
    }

    public HotelRoom amenities(String amenities) {
        this.setAmenities(amenities);
        return this;
    }

    public void setAmenities(String amenities) {
        this.amenities = amenities;
    }

    public BigDecimal getPricePerNight() {
        return this.pricePerNight;
    }

    public HotelRoom pricePerNight(BigDecimal pricePerNight) {
        this.setPricePerNight(pricePerNight);
        return this;
    }

    public void setPricePerNight(BigDecimal pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public Integer getTotalRooms() {
        return this.totalRooms;
    }

    public HotelRoom totalRooms(Integer totalRooms) {
        this.setTotalRooms(totalRooms);
        return this;
    }

    public void setTotalRooms(Integer totalRooms) {
        this.totalRooms = totalRooms;
    }

    public Integer getAvailableRooms() {
        return this.availableRooms;
    }

    public HotelRoom availableRooms(Integer availableRooms) {
        this.setAvailableRooms(availableRooms);
        return this;
    }

    public void setAvailableRooms(Integer availableRooms) {
        this.availableRooms = availableRooms;
    }

    public Hotel getHotel() {
        return this.hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public HotelRoom hotel(Hotel hotel) {
        this.setHotel(hotel);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof HotelRoom)) {
            return false;
        }
        return getId() != null && getId().equals(((HotelRoom) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "HotelRoom{" +
            "id=" + getId() +
            ", roomCode='" + getRoomCode() + "'" +
            ", roomType='" + getRoomType() + "'" +
            ", roomName='" + getRoomName() + "'" +
            ", maxGuests=" + getMaxGuests() +
            ", amenities='" + getAmenities() + "'" +
            ", pricePerNight=" + getPricePerNight() +
            ", totalRooms=" + getTotalRooms() +
            ", availableRooms=" + getAvailableRooms() +
            "}";
    }
}
