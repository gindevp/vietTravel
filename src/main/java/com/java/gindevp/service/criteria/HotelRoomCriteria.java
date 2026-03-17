package com.java.gindevp.service.criteria;

import com.java.gindevp.domain.enumeration.RoomTypeCode;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.java.gindevp.domain.HotelRoom} entity. This class is used
 * in {@link com.java.gindevp.web.rest.HotelRoomResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /hotel-rooms?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class HotelRoomCriteria implements Serializable, Criteria {

    /**
     * Class for filtering RoomTypeCode
     */
    public static class RoomTypeCodeFilter extends Filter<RoomTypeCode> {

        public RoomTypeCodeFilter() {}

        public RoomTypeCodeFilter(RoomTypeCodeFilter filter) {
            super(filter);
        }

        @Override
        public RoomTypeCodeFilter copy() {
            return new RoomTypeCodeFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter roomCode;

    private RoomTypeCodeFilter roomType;

    private StringFilter roomName;

    private IntegerFilter maxGuests;

    private BigDecimalFilter pricePerNight;

    private IntegerFilter totalRooms;

    private IntegerFilter availableRooms;

    private LongFilter hotelId;

    private Boolean distinct;

    public HotelRoomCriteria() {}

    public HotelRoomCriteria(HotelRoomCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.roomCode = other.optionalRoomCode().map(StringFilter::copy).orElse(null);
        this.roomType = other.optionalRoomType().map(RoomTypeCodeFilter::copy).orElse(null);
        this.roomName = other.optionalRoomName().map(StringFilter::copy).orElse(null);
        this.maxGuests = other.optionalMaxGuests().map(IntegerFilter::copy).orElse(null);
        this.pricePerNight = other.optionalPricePerNight().map(BigDecimalFilter::copy).orElse(null);
        this.totalRooms = other.optionalTotalRooms().map(IntegerFilter::copy).orElse(null);
        this.availableRooms = other.optionalAvailableRooms().map(IntegerFilter::copy).orElse(null);
        this.hotelId = other.optionalHotelId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public HotelRoomCriteria copy() {
        return new HotelRoomCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getRoomCode() {
        return roomCode;
    }

    public Optional<StringFilter> optionalRoomCode() {
        return Optional.ofNullable(roomCode);
    }

    public StringFilter roomCode() {
        if (roomCode == null) {
            setRoomCode(new StringFilter());
        }
        return roomCode;
    }

    public void setRoomCode(StringFilter roomCode) {
        this.roomCode = roomCode;
    }

    public RoomTypeCodeFilter getRoomType() {
        return roomType;
    }

    public Optional<RoomTypeCodeFilter> optionalRoomType() {
        return Optional.ofNullable(roomType);
    }

    public RoomTypeCodeFilter roomType() {
        if (roomType == null) {
            setRoomType(new RoomTypeCodeFilter());
        }
        return roomType;
    }

    public void setRoomType(RoomTypeCodeFilter roomType) {
        this.roomType = roomType;
    }

    public StringFilter getRoomName() {
        return roomName;
    }

    public Optional<StringFilter> optionalRoomName() {
        return Optional.ofNullable(roomName);
    }

    public StringFilter roomName() {
        if (roomName == null) {
            setRoomName(new StringFilter());
        }
        return roomName;
    }

    public void setRoomName(StringFilter roomName) {
        this.roomName = roomName;
    }

    public IntegerFilter getMaxGuests() {
        return maxGuests;
    }

    public Optional<IntegerFilter> optionalMaxGuests() {
        return Optional.ofNullable(maxGuests);
    }

    public IntegerFilter maxGuests() {
        if (maxGuests == null) {
            setMaxGuests(new IntegerFilter());
        }
        return maxGuests;
    }

    public void setMaxGuests(IntegerFilter maxGuests) {
        this.maxGuests = maxGuests;
    }

    public BigDecimalFilter getPricePerNight() {
        return pricePerNight;
    }

    public Optional<BigDecimalFilter> optionalPricePerNight() {
        return Optional.ofNullable(pricePerNight);
    }

    public BigDecimalFilter pricePerNight() {
        if (pricePerNight == null) {
            setPricePerNight(new BigDecimalFilter());
        }
        return pricePerNight;
    }

    public void setPricePerNight(BigDecimalFilter pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public IntegerFilter getTotalRooms() {
        return totalRooms;
    }

    public Optional<IntegerFilter> optionalTotalRooms() {
        return Optional.ofNullable(totalRooms);
    }

    public IntegerFilter totalRooms() {
        if (totalRooms == null) {
            setTotalRooms(new IntegerFilter());
        }
        return totalRooms;
    }

    public void setTotalRooms(IntegerFilter totalRooms) {
        this.totalRooms = totalRooms;
    }

    public IntegerFilter getAvailableRooms() {
        return availableRooms;
    }

    public Optional<IntegerFilter> optionalAvailableRooms() {
        return Optional.ofNullable(availableRooms);
    }

    public IntegerFilter availableRooms() {
        if (availableRooms == null) {
            setAvailableRooms(new IntegerFilter());
        }
        return availableRooms;
    }

    public void setAvailableRooms(IntegerFilter availableRooms) {
        this.availableRooms = availableRooms;
    }

    public LongFilter getHotelId() {
        return hotelId;
    }

    public Optional<LongFilter> optionalHotelId() {
        return Optional.ofNullable(hotelId);
    }

    public LongFilter hotelId() {
        if (hotelId == null) {
            setHotelId(new LongFilter());
        }
        return hotelId;
    }

    public void setHotelId(LongFilter hotelId) {
        this.hotelId = hotelId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final HotelRoomCriteria that = (HotelRoomCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(roomCode, that.roomCode) &&
            Objects.equals(roomType, that.roomType) &&
            Objects.equals(roomName, that.roomName) &&
            Objects.equals(maxGuests, that.maxGuests) &&
            Objects.equals(pricePerNight, that.pricePerNight) &&
            Objects.equals(totalRooms, that.totalRooms) &&
            Objects.equals(availableRooms, that.availableRooms) &&
            Objects.equals(hotelId, that.hotelId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, roomCode, roomType, roomName, maxGuests, pricePerNight, totalRooms, availableRooms, hotelId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "HotelRoomCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalRoomCode().map(f -> "roomCode=" + f + ", ").orElse("") +
            optionalRoomType().map(f -> "roomType=" + f + ", ").orElse("") +
            optionalRoomName().map(f -> "roomName=" + f + ", ").orElse("") +
            optionalMaxGuests().map(f -> "maxGuests=" + f + ", ").orElse("") +
            optionalPricePerNight().map(f -> "pricePerNight=" + f + ", ").orElse("") +
            optionalTotalRooms().map(f -> "totalRooms=" + f + ", ").orElse("") +
            optionalAvailableRooms().map(f -> "availableRooms=" + f + ", ").orElse("") +
            optionalHotelId().map(f -> "hotelId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
