package com.java.gindevp.service.dto;

import com.java.gindevp.domain.enumeration.TourCategory;
import com.java.gindevp.domain.enumeration.TourRegion;
import com.java.gindevp.domain.enumeration.TourStatus;
import com.java.gindevp.domain.enumeration.TravelStyle;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * A DTO for the {@link com.java.gindevp.domain.Tour} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TourDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 255)
    private String name;

    @NotNull
    @Size(max = 50)
    private String tourCode;

    @NotNull
    private TourRegion region;

    @NotNull
    private TourCategory category;

    @NotNull
    private TravelStyle travelStyle;

    @NotNull
    @Min(value = 1)
    private Integer durationDays;

    @NotNull
    @Min(value = 0)
    private Integer durationNights;

    @NotNull
    @Size(max = 255)
    private String departurePoint;

    @NotNull
    @Size(max = 255)
    private String destination;

    @Lob
    private String overview;

    @Lob
    private String thingsToKnow;

    @Lob
    private String cancellationPolicy;

    @Lob
    private String paymentPolicy;

    @Lob
    private String refundPolicy;

    @Lob
    private String termsAndConditions;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal basePriceAdult;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal basePriceChild;

    @DecimalMin(value = "0")
    private BigDecimal basePriceInfant;

    @NotNull
    @Min(value = 1)
    private Integer contactOnlyAbove;

    @NotNull
    private TourStatus status;

    @NotNull
    private AgencyDTO agency;

    private UserDTO createdBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTourCode() {
        return tourCode;
    }

    public void setTourCode(String tourCode) {
        this.tourCode = tourCode;
    }

    public TourRegion getRegion() {
        return region;
    }

    public void setRegion(TourRegion region) {
        this.region = region;
    }

    public TourCategory getCategory() {
        return category;
    }

    public void setCategory(TourCategory category) {
        this.category = category;
    }

    public TravelStyle getTravelStyle() {
        return travelStyle;
    }

    public void setTravelStyle(TravelStyle travelStyle) {
        this.travelStyle = travelStyle;
    }

    public Integer getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(Integer durationDays) {
        this.durationDays = durationDays;
    }

    public Integer getDurationNights() {
        return durationNights;
    }

    public void setDurationNights(Integer durationNights) {
        this.durationNights = durationNights;
    }

    public String getDeparturePoint() {
        return departurePoint;
    }

    public void setDeparturePoint(String departurePoint) {
        this.departurePoint = departurePoint;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getOverview() {
        return overview;
    }

    public void setOverview(String overview) {
        this.overview = overview;
    }

    public String getThingsToKnow() {
        return thingsToKnow;
    }

    public void setThingsToKnow(String thingsToKnow) {
        this.thingsToKnow = thingsToKnow;
    }

    public String getCancellationPolicy() {
        return cancellationPolicy;
    }

    public void setCancellationPolicy(String cancellationPolicy) {
        this.cancellationPolicy = cancellationPolicy;
    }

    public String getPaymentPolicy() {
        return paymentPolicy;
    }

    public void setPaymentPolicy(String paymentPolicy) {
        this.paymentPolicy = paymentPolicy;
    }

    public String getRefundPolicy() {
        return refundPolicy;
    }

    public void setRefundPolicy(String refundPolicy) {
        this.refundPolicy = refundPolicy;
    }

    public String getTermsAndConditions() {
        return termsAndConditions;
    }

    public void setTermsAndConditions(String termsAndConditions) {
        this.termsAndConditions = termsAndConditions;
    }

    public BigDecimal getBasePriceAdult() {
        return basePriceAdult;
    }

    public void setBasePriceAdult(BigDecimal basePriceAdult) {
        this.basePriceAdult = basePriceAdult;
    }

    public BigDecimal getBasePriceChild() {
        return basePriceChild;
    }

    public void setBasePriceChild(BigDecimal basePriceChild) {
        this.basePriceChild = basePriceChild;
    }

    public BigDecimal getBasePriceInfant() {
        return basePriceInfant;
    }

    public void setBasePriceInfant(BigDecimal basePriceInfant) {
        this.basePriceInfant = basePriceInfant;
    }

    public Integer getContactOnlyAbove() {
        return contactOnlyAbove;
    }

    public void setContactOnlyAbove(Integer contactOnlyAbove) {
        this.contactOnlyAbove = contactOnlyAbove;
    }

    public TourStatus getStatus() {
        return status;
    }

    public void setStatus(TourStatus status) {
        this.status = status;
    }

    public AgencyDTO getAgency() {
        return agency;
    }

    public void setAgency(AgencyDTO agency) {
        this.agency = agency;
    }

    public UserDTO getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(UserDTO createdBy) {
        this.createdBy = createdBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TourDTO)) {
            return false;
        }

        TourDTO tourDTO = (TourDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, tourDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TourDTO{" +
            "id=" + getId() +
            ", name='" + getName() + "'" +
            ", tourCode='" + getTourCode() + "'" +
            ", region='" + getRegion() + "'" +
            ", category='" + getCategory() + "'" +
            ", travelStyle='" + getTravelStyle() + "'" +
            ", durationDays=" + getDurationDays() +
            ", durationNights=" + getDurationNights() +
            ", departurePoint='" + getDeparturePoint() + "'" +
            ", destination='" + getDestination() + "'" +
            ", overview='" + getOverview() + "'" +
            ", thingsToKnow='" + getThingsToKnow() + "'" +
            ", cancellationPolicy='" + getCancellationPolicy() + "'" +
            ", paymentPolicy='" + getPaymentPolicy() + "'" +
            ", refundPolicy='" + getRefundPolicy() + "'" +
            ", termsAndConditions='" + getTermsAndConditions() + "'" +
            ", basePriceAdult=" + getBasePriceAdult() +
            ", basePriceChild=" + getBasePriceChild() +
            ", basePriceInfant=" + getBasePriceInfant() +
            ", contactOnlyAbove=" + getContactOnlyAbove() +
            ", status='" + getStatus() + "'" +
            ", agency=" + getAgency() +
            ", createdBy=" + getCreatedBy() +
            "}";
    }
}
