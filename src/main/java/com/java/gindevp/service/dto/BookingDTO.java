package com.java.gindevp.service.dto;

import com.java.gindevp.domain.enumeration.BookingStatus;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.java.gindevp.domain.Booking} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class BookingDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 50)
    private String bookingCode;

    @NotNull
    @Size(max = 100)
    private String contactName;

    @NotNull
    @Size(max = 100)
    private String contactEmail;

    @NotNull
    @Size(max = 20)
    private String contactPhone;

    @NotNull
    @Min(value = 0)
    private Integer adults;

    @NotNull
    @Min(value = 0)
    private Integer children;

    @NotNull
    @Min(value = 0)
    private Integer infants;

    @NotNull
    @Min(value = 1)
    private Integer totalGuests;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal subTotal;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal flightSurcharge;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal hotelSurcharge;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal discountAmount;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal totalAmount;

    @Lob
    private String specialRequest;

    private Instant expiresAt;

    @NotNull
    private BookingStatus status;

    @NotNull
    private UserDTO customer;

    @NotNull
    private TourDTO tour;

    @NotNull
    private TourDepartureDTO departure;

    private DepartureFlightOptionDTO selectedDepartureFlightOption;

    private DepartureRoomOptionDTO selectedDepartureRoomOption;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBookingCode() {
        return bookingCode;
    }

    public void setBookingCode(String bookingCode) {
        this.bookingCode = bookingCode;
    }

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public Integer getAdults() {
        return adults;
    }

    public void setAdults(Integer adults) {
        this.adults = adults;
    }

    public Integer getChildren() {
        return children;
    }

    public void setChildren(Integer children) {
        this.children = children;
    }

    public Integer getInfants() {
        return infants;
    }

    public void setInfants(Integer infants) {
        this.infants = infants;
    }

    public Integer getTotalGuests() {
        return totalGuests;
    }

    public void setTotalGuests(Integer totalGuests) {
        this.totalGuests = totalGuests;
    }

    public BigDecimal getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(BigDecimal subTotal) {
        this.subTotal = subTotal;
    }

    public BigDecimal getFlightSurcharge() {
        return flightSurcharge;
    }

    public void setFlightSurcharge(BigDecimal flightSurcharge) {
        this.flightSurcharge = flightSurcharge;
    }

    public BigDecimal getHotelSurcharge() {
        return hotelSurcharge;
    }

    public void setHotelSurcharge(BigDecimal hotelSurcharge) {
        this.hotelSurcharge = hotelSurcharge;
    }

    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(BigDecimal discountAmount) {
        this.discountAmount = discountAmount;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getSpecialRequest() {
        return specialRequest;
    }

    public void setSpecialRequest(String specialRequest) {
        this.specialRequest = specialRequest;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public UserDTO getCustomer() {
        return customer;
    }

    public void setCustomer(UserDTO customer) {
        this.customer = customer;
    }

    public TourDTO getTour() {
        return tour;
    }

    public void setTour(TourDTO tour) {
        this.tour = tour;
    }

    public TourDepartureDTO getDeparture() {
        return departure;
    }

    public void setDeparture(TourDepartureDTO departure) {
        this.departure = departure;
    }

    public DepartureFlightOptionDTO getSelectedDepartureFlightOption() {
        return selectedDepartureFlightOption;
    }

    public void setSelectedDepartureFlightOption(DepartureFlightOptionDTO selectedDepartureFlightOption) {
        this.selectedDepartureFlightOption = selectedDepartureFlightOption;
    }

    public DepartureRoomOptionDTO getSelectedDepartureRoomOption() {
        return selectedDepartureRoomOption;
    }

    public void setSelectedDepartureRoomOption(DepartureRoomOptionDTO selectedDepartureRoomOption) {
        this.selectedDepartureRoomOption = selectedDepartureRoomOption;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BookingDTO)) {
            return false;
        }

        BookingDTO bookingDTO = (BookingDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, bookingDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "BookingDTO{" +
            "id=" + getId() +
            ", bookingCode='" + getBookingCode() + "'" +
            ", contactName='" + getContactName() + "'" +
            ", contactEmail='" + getContactEmail() + "'" +
            ", contactPhone='" + getContactPhone() + "'" +
            ", adults=" + getAdults() +
            ", children=" + getChildren() +
            ", infants=" + getInfants() +
            ", totalGuests=" + getTotalGuests() +
            ", subTotal=" + getSubTotal() +
            ", flightSurcharge=" + getFlightSurcharge() +
            ", hotelSurcharge=" + getHotelSurcharge() +
            ", discountAmount=" + getDiscountAmount() +
            ", totalAmount=" + getTotalAmount() +
            ", specialRequest='" + getSpecialRequest() + "'" +
            ", expiresAt='" + getExpiresAt() + "'" +
            ", status='" + getStatus() + "'" +
            ", customer=" + getCustomer() +
            ", tour=" + getTour() +
            ", departure=" + getDeparture() +
            ", selectedDepartureFlightOption=" + getSelectedDepartureFlightOption() +
            ", selectedDepartureRoomOption=" + getSelectedDepartureRoomOption() +
            "}";
    }
}
