package com.java.gindevp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.java.gindevp.domain.enumeration.BookingStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;

/**
 * A Booking.
 */
@Entity
@Table(name = "booking")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Booking implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "booking_code", length = 50, nullable = false, unique = true)
    private String bookingCode;

    @NotNull
    @Size(max = 100)
    @Column(name = "contact_name", length = 100, nullable = false)
    private String contactName;

    @NotNull
    @Size(max = 100)
    @Column(name = "contact_email", length = 100, nullable = false)
    private String contactEmail;

    @NotNull
    @Size(max = 20)
    @Column(name = "contact_phone", length = 20, nullable = false)
    private String contactPhone;

    @NotNull
    @Min(value = 0)
    @Column(name = "adults", nullable = false)
    private Integer adults;

    @NotNull
    @Min(value = 0)
    @Column(name = "children", nullable = false)
    private Integer children;

    @NotNull
    @Min(value = 0)
    @Column(name = "infants", nullable = false)
    private Integer infants;

    @NotNull
    @Min(value = 1)
    @Column(name = "total_guests", nullable = false)
    private Integer totalGuests;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "sub_total", precision = 21, scale = 2, nullable = false)
    private BigDecimal subTotal;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "flight_surcharge", precision = 21, scale = 2, nullable = false)
    private BigDecimal flightSurcharge;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "hotel_surcharge", precision = 21, scale = 2, nullable = false)
    private BigDecimal hotelSurcharge;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "discount_amount", precision = 21, scale = 2, nullable = false)
    private BigDecimal discountAmount;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "total_amount", precision = 21, scale = 2, nullable = false)
    private BigDecimal totalAmount;

    @Lob
    @Column(name = "special_request")
    private String specialRequest;

    @Column(name = "expires_at")
    private Instant expiresAt;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private BookingStatus status;

    @ManyToOne(optional = false)
    @NotNull
    private User customer;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "agency", "createdBy" }, allowSetters = true)
    private Tour tour;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "tour" }, allowSetters = true)
    private TourDeparture departure;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "departure", "flightFare" }, allowSetters = true)
    private DepartureFlightOption selectedDepartureFlightOption;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "departure", "hotelRoom" }, allowSetters = true)
    private DepartureRoomOption selectedDepartureRoomOption;

    @JsonIgnoreProperties(value = { "booking", "tour", "reviewer" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "booking")
    private TourReview tourReview;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Booking id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBookingCode() {
        return this.bookingCode;
    }

    public Booking bookingCode(String bookingCode) {
        this.setBookingCode(bookingCode);
        return this;
    }

    public void setBookingCode(String bookingCode) {
        this.bookingCode = bookingCode;
    }

    public String getContactName() {
        return this.contactName;
    }

    public Booking contactName(String contactName) {
        this.setContactName(contactName);
        return this;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getContactEmail() {
        return this.contactEmail;
    }

    public Booking contactEmail(String contactEmail) {
        this.setContactEmail(contactEmail);
        return this;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getContactPhone() {
        return this.contactPhone;
    }

    public Booking contactPhone(String contactPhone) {
        this.setContactPhone(contactPhone);
        return this;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public Integer getAdults() {
        return this.adults;
    }

    public Booking adults(Integer adults) {
        this.setAdults(adults);
        return this;
    }

    public void setAdults(Integer adults) {
        this.adults = adults;
    }

    public Integer getChildren() {
        return this.children;
    }

    public Booking children(Integer children) {
        this.setChildren(children);
        return this;
    }

    public void setChildren(Integer children) {
        this.children = children;
    }

    public Integer getInfants() {
        return this.infants;
    }

    public Booking infants(Integer infants) {
        this.setInfants(infants);
        return this;
    }

    public void setInfants(Integer infants) {
        this.infants = infants;
    }

    public Integer getTotalGuests() {
        return this.totalGuests;
    }

    public Booking totalGuests(Integer totalGuests) {
        this.setTotalGuests(totalGuests);
        return this;
    }

    public void setTotalGuests(Integer totalGuests) {
        this.totalGuests = totalGuests;
    }

    public BigDecimal getSubTotal() {
        return this.subTotal;
    }

    public Booking subTotal(BigDecimal subTotal) {
        this.setSubTotal(subTotal);
        return this;
    }

    public void setSubTotal(BigDecimal subTotal) {
        this.subTotal = subTotal;
    }

    public BigDecimal getFlightSurcharge() {
        return this.flightSurcharge;
    }

    public Booking flightSurcharge(BigDecimal flightSurcharge) {
        this.setFlightSurcharge(flightSurcharge);
        return this;
    }

    public void setFlightSurcharge(BigDecimal flightSurcharge) {
        this.flightSurcharge = flightSurcharge;
    }

    public BigDecimal getHotelSurcharge() {
        return this.hotelSurcharge;
    }

    public Booking hotelSurcharge(BigDecimal hotelSurcharge) {
        this.setHotelSurcharge(hotelSurcharge);
        return this;
    }

    public void setHotelSurcharge(BigDecimal hotelSurcharge) {
        this.hotelSurcharge = hotelSurcharge;
    }

    public BigDecimal getDiscountAmount() {
        return this.discountAmount;
    }

    public Booking discountAmount(BigDecimal discountAmount) {
        this.setDiscountAmount(discountAmount);
        return this;
    }

    public void setDiscountAmount(BigDecimal discountAmount) {
        this.discountAmount = discountAmount;
    }

    public BigDecimal getTotalAmount() {
        return this.totalAmount;
    }

    public Booking totalAmount(BigDecimal totalAmount) {
        this.setTotalAmount(totalAmount);
        return this;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getSpecialRequest() {
        return this.specialRequest;
    }

    public Booking specialRequest(String specialRequest) {
        this.setSpecialRequest(specialRequest);
        return this;
    }

    public void setSpecialRequest(String specialRequest) {
        this.specialRequest = specialRequest;
    }

    public Instant getExpiresAt() {
        return this.expiresAt;
    }

    public Booking expiresAt(Instant expiresAt) {
        this.setExpiresAt(expiresAt);
        return this;
    }

    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }

    public BookingStatus getStatus() {
        return this.status;
    }

    public Booking status(BookingStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public User getCustomer() {
        return this.customer;
    }

    public void setCustomer(User user) {
        this.customer = user;
    }

    public Booking customer(User user) {
        this.setCustomer(user);
        return this;
    }

    public Tour getTour() {
        return this.tour;
    }

    public void setTour(Tour tour) {
        this.tour = tour;
    }

    public Booking tour(Tour tour) {
        this.setTour(tour);
        return this;
    }

    public TourDeparture getDeparture() {
        return this.departure;
    }

    public void setDeparture(TourDeparture tourDeparture) {
        this.departure = tourDeparture;
    }

    public Booking departure(TourDeparture tourDeparture) {
        this.setDeparture(tourDeparture);
        return this;
    }

    public DepartureFlightOption getSelectedDepartureFlightOption() {
        return this.selectedDepartureFlightOption;
    }

    public void setSelectedDepartureFlightOption(DepartureFlightOption departureFlightOption) {
        this.selectedDepartureFlightOption = departureFlightOption;
    }

    public Booking selectedDepartureFlightOption(DepartureFlightOption departureFlightOption) {
        this.setSelectedDepartureFlightOption(departureFlightOption);
        return this;
    }

    public DepartureRoomOption getSelectedDepartureRoomOption() {
        return this.selectedDepartureRoomOption;
    }

    public void setSelectedDepartureRoomOption(DepartureRoomOption departureRoomOption) {
        this.selectedDepartureRoomOption = departureRoomOption;
    }

    public Booking selectedDepartureRoomOption(DepartureRoomOption departureRoomOption) {
        this.setSelectedDepartureRoomOption(departureRoomOption);
        return this;
    }

    public TourReview getTourReview() {
        return this.tourReview;
    }

    public void setTourReview(TourReview tourReview) {
        if (this.tourReview != null) {
            this.tourReview.setBooking(null);
        }
        if (tourReview != null) {
            tourReview.setBooking(this);
        }
        this.tourReview = tourReview;
    }

    public Booking tourReview(TourReview tourReview) {
        this.setTourReview(tourReview);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Booking)) {
            return false;
        }
        return getId() != null && getId().equals(((Booking) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Booking{" +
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
            "}";
    }
}
