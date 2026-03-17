package com.java.gindevp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.java.gindevp.domain.enumeration.TourCategory;
import com.java.gindevp.domain.enumeration.TourRegion;
import com.java.gindevp.domain.enumeration.TourStatus;
import com.java.gindevp.domain.enumeration.TravelStyle;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * A Tour.
 */
@Entity
@Table(name = "tour")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Tour implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 255)
    @Column(name = "name", length = 255, nullable = false)
    private String name;

    @NotNull
    @Size(max = 50)
    @Column(name = "tour_code", length = 50, nullable = false, unique = true)
    private String tourCode;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "region", nullable = false)
    private TourRegion region;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false)
    private TourCategory category;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "travel_style", nullable = false)
    private TravelStyle travelStyle;

    @NotNull
    @Min(value = 1)
    @Column(name = "duration_days", nullable = false)
    private Integer durationDays;

    @NotNull
    @Min(value = 0)
    @Column(name = "duration_nights", nullable = false)
    private Integer durationNights;

    @NotNull
    @Size(max = 255)
    @Column(name = "departure_point", length = 255, nullable = false)
    private String departurePoint;

    @NotNull
    @Size(max = 255)
    @Column(name = "destination", length = 255, nullable = false)
    private String destination;

    @Lob
    @Column(name = "overview")
    private String overview;

    @Lob
    @Column(name = "things_to_know")
    private String thingsToKnow;

    @Lob
    @Column(name = "cancellation_policy")
    private String cancellationPolicy;

    @Lob
    @Column(name = "payment_policy")
    private String paymentPolicy;

    @Lob
    @Column(name = "refund_policy")
    private String refundPolicy;

    @Lob
    @Column(name = "terms_and_conditions")
    private String termsAndConditions;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "base_price_adult", precision = 21, scale = 2, nullable = false)
    private BigDecimal basePriceAdult;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "base_price_child", precision = 21, scale = 2, nullable = false)
    private BigDecimal basePriceChild;

    @DecimalMin(value = "0")
    @Column(name = "base_price_infant", precision = 21, scale = 2)
    private BigDecimal basePriceInfant;

    @NotNull
    @Min(value = 1)
    @Column(name = "contact_only_above", nullable = false)
    private Integer contactOnlyAbove;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private TourStatus status;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "owner" }, allowSetters = true)
    private Agency agency;

    @ManyToOne(fetch = FetchType.LAZY)
    private User createdBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Tour id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public Tour name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTourCode() {
        return this.tourCode;
    }

    public Tour tourCode(String tourCode) {
        this.setTourCode(tourCode);
        return this;
    }

    public void setTourCode(String tourCode) {
        this.tourCode = tourCode;
    }

    public TourRegion getRegion() {
        return this.region;
    }

    public Tour region(TourRegion region) {
        this.setRegion(region);
        return this;
    }

    public void setRegion(TourRegion region) {
        this.region = region;
    }

    public TourCategory getCategory() {
        return this.category;
    }

    public Tour category(TourCategory category) {
        this.setCategory(category);
        return this;
    }

    public void setCategory(TourCategory category) {
        this.category = category;
    }

    public TravelStyle getTravelStyle() {
        return this.travelStyle;
    }

    public Tour travelStyle(TravelStyle travelStyle) {
        this.setTravelStyle(travelStyle);
        return this;
    }

    public void setTravelStyle(TravelStyle travelStyle) {
        this.travelStyle = travelStyle;
    }

    public Integer getDurationDays() {
        return this.durationDays;
    }

    public Tour durationDays(Integer durationDays) {
        this.setDurationDays(durationDays);
        return this;
    }

    public void setDurationDays(Integer durationDays) {
        this.durationDays = durationDays;
    }

    public Integer getDurationNights() {
        return this.durationNights;
    }

    public Tour durationNights(Integer durationNights) {
        this.setDurationNights(durationNights);
        return this;
    }

    public void setDurationNights(Integer durationNights) {
        this.durationNights = durationNights;
    }

    public String getDeparturePoint() {
        return this.departurePoint;
    }

    public Tour departurePoint(String departurePoint) {
        this.setDeparturePoint(departurePoint);
        return this;
    }

    public void setDeparturePoint(String departurePoint) {
        this.departurePoint = departurePoint;
    }

    public String getDestination() {
        return this.destination;
    }

    public Tour destination(String destination) {
        this.setDestination(destination);
        return this;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getOverview() {
        return this.overview;
    }

    public Tour overview(String overview) {
        this.setOverview(overview);
        return this;
    }

    public void setOverview(String overview) {
        this.overview = overview;
    }

    public String getThingsToKnow() {
        return this.thingsToKnow;
    }

    public Tour thingsToKnow(String thingsToKnow) {
        this.setThingsToKnow(thingsToKnow);
        return this;
    }

    public void setThingsToKnow(String thingsToKnow) {
        this.thingsToKnow = thingsToKnow;
    }

    public String getCancellationPolicy() {
        return this.cancellationPolicy;
    }

    public Tour cancellationPolicy(String cancellationPolicy) {
        this.setCancellationPolicy(cancellationPolicy);
        return this;
    }

    public void setCancellationPolicy(String cancellationPolicy) {
        this.cancellationPolicy = cancellationPolicy;
    }

    public String getPaymentPolicy() {
        return this.paymentPolicy;
    }

    public Tour paymentPolicy(String paymentPolicy) {
        this.setPaymentPolicy(paymentPolicy);
        return this;
    }

    public void setPaymentPolicy(String paymentPolicy) {
        this.paymentPolicy = paymentPolicy;
    }

    public String getRefundPolicy() {
        return this.refundPolicy;
    }

    public Tour refundPolicy(String refundPolicy) {
        this.setRefundPolicy(refundPolicy);
        return this;
    }

    public void setRefundPolicy(String refundPolicy) {
        this.refundPolicy = refundPolicy;
    }

    public String getTermsAndConditions() {
        return this.termsAndConditions;
    }

    public Tour termsAndConditions(String termsAndConditions) {
        this.setTermsAndConditions(termsAndConditions);
        return this;
    }

    public void setTermsAndConditions(String termsAndConditions) {
        this.termsAndConditions = termsAndConditions;
    }

    public BigDecimal getBasePriceAdult() {
        return this.basePriceAdult;
    }

    public Tour basePriceAdult(BigDecimal basePriceAdult) {
        this.setBasePriceAdult(basePriceAdult);
        return this;
    }

    public void setBasePriceAdult(BigDecimal basePriceAdult) {
        this.basePriceAdult = basePriceAdult;
    }

    public BigDecimal getBasePriceChild() {
        return this.basePriceChild;
    }

    public Tour basePriceChild(BigDecimal basePriceChild) {
        this.setBasePriceChild(basePriceChild);
        return this;
    }

    public void setBasePriceChild(BigDecimal basePriceChild) {
        this.basePriceChild = basePriceChild;
    }

    public BigDecimal getBasePriceInfant() {
        return this.basePriceInfant;
    }

    public Tour basePriceInfant(BigDecimal basePriceInfant) {
        this.setBasePriceInfant(basePriceInfant);
        return this;
    }

    public void setBasePriceInfant(BigDecimal basePriceInfant) {
        this.basePriceInfant = basePriceInfant;
    }

    public Integer getContactOnlyAbove() {
        return this.contactOnlyAbove;
    }

    public Tour contactOnlyAbove(Integer contactOnlyAbove) {
        this.setContactOnlyAbove(contactOnlyAbove);
        return this;
    }

    public void setContactOnlyAbove(Integer contactOnlyAbove) {
        this.contactOnlyAbove = contactOnlyAbove;
    }

    public TourStatus getStatus() {
        return this.status;
    }

    public Tour status(TourStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(TourStatus status) {
        this.status = status;
    }

    public Agency getAgency() {
        return this.agency;
    }

    public void setAgency(Agency agency) {
        this.agency = agency;
    }

    public Tour agency(Agency agency) {
        this.setAgency(agency);
        return this;
    }

    public User getCreatedBy() {
        return this.createdBy;
    }

    public void setCreatedBy(User user) {
        this.createdBy = user;
    }

    public Tour createdBy(User user) {
        this.setCreatedBy(user);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tour)) {
            return false;
        }
        return getId() != null && getId().equals(((Tour) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Tour{" +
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
            "}";
    }
}
