package com.java.gindevp.service.dto;

import com.java.gindevp.domain.enumeration.RoomTypeCode;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * A DTO for the {@link com.java.gindevp.domain.HotelRoom} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class HotelRoomDTO implements Serializable {

    private Long id;

    @Size(max = 30)
    private String roomCode;

    @NotNull
    private RoomTypeCode roomType;

    @NotNull
    @Size(max = 255)
    private String roomName;

    @NotNull
    @Min(value = 1)
    private Integer maxGuests;

    @Lob
    private String amenities;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal pricePerNight;

    @NotNull
    @Min(value = 0)
    private Integer totalRooms;

    @NotNull
    @Min(value = 0)
    private Integer availableRooms;

    @NotNull
    private HotelDTO hotel;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoomCode() {
        return roomCode;
    }

    public void setRoomCode(String roomCode) {
        this.roomCode = roomCode;
    }

    public RoomTypeCode getRoomType() {
        return roomType;
    }

    public void setRoomType(RoomTypeCode roomType) {
        this.roomType = roomType;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public Integer getMaxGuests() {
        return maxGuests;
    }

    public void setMaxGuests(Integer maxGuests) {
        this.maxGuests = maxGuests;
    }

    public String getAmenities() {
        return amenities;
    }

    public void setAmenities(String amenities) {
        this.amenities = amenities;
    }

    public BigDecimal getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(BigDecimal pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public Integer getTotalRooms() {
        return totalRooms;
    }

    public void setTotalRooms(Integer totalRooms) {
        this.totalRooms = totalRooms;
    }

    public Integer getAvailableRooms() {
        return availableRooms;
    }

    public void setAvailableRooms(Integer availableRooms) {
        this.availableRooms = availableRooms;
    }

    public HotelDTO getHotel() {
        return hotel;
    }

    public void setHotel(HotelDTO hotel) {
        this.hotel = hotel;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof HotelRoomDTO)) {
            return false;
        }

        HotelRoomDTO hotelRoomDTO = (HotelRoomDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, hotelRoomDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "HotelRoomDTO{" +
            "id=" + getId() +
            ", roomCode='" + getRoomCode() + "'" +
            ", roomType='" + getRoomType() + "'" +
            ", roomName='" + getRoomName() + "'" +
            ", maxGuests=" + getMaxGuests() +
            ", amenities='" + getAmenities() + "'" +
            ", pricePerNight=" + getPricePerNight() +
            ", totalRooms=" + getTotalRooms() +
            ", availableRooms=" + getAvailableRooms() +
            ", hotel=" + getHotel() +
            "}";
    }
}
