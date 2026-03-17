package com.java.gindevp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * A GroupDiscountRule.
 */
@Entity
@Table(name = "group_discount_rule")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class GroupDiscountRule implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Min(value = 1)
    @Column(name = "min_guests", nullable = false)
    private Integer minGuests;

    @Min(value = 1)
    @Column(name = "max_guests")
    private Integer maxGuests;

    @NotNull
    @DecimalMin(value = "0")
    @DecimalMax(value = "100")
    @Column(name = "discount_percent", precision = 21, scale = 2, nullable = false)
    private BigDecimal discountPercent;

    @NotNull
    @Column(name = "active", nullable = false)
    private Boolean active;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "agency", "createdBy" }, allowSetters = true)
    private Tour tour;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public GroupDiscountRule id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getMinGuests() {
        return this.minGuests;
    }

    public GroupDiscountRule minGuests(Integer minGuests) {
        this.setMinGuests(minGuests);
        return this;
    }

    public void setMinGuests(Integer minGuests) {
        this.minGuests = minGuests;
    }

    public Integer getMaxGuests() {
        return this.maxGuests;
    }

    public GroupDiscountRule maxGuests(Integer maxGuests) {
        this.setMaxGuests(maxGuests);
        return this;
    }

    public void setMaxGuests(Integer maxGuests) {
        this.maxGuests = maxGuests;
    }

    public BigDecimal getDiscountPercent() {
        return this.discountPercent;
    }

    public GroupDiscountRule discountPercent(BigDecimal discountPercent) {
        this.setDiscountPercent(discountPercent);
        return this;
    }

    public void setDiscountPercent(BigDecimal discountPercent) {
        this.discountPercent = discountPercent;
    }

    public Boolean getActive() {
        return this.active;
    }

    public GroupDiscountRule active(Boolean active) {
        this.setActive(active);
        return this;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Tour getTour() {
        return this.tour;
    }

    public void setTour(Tour tour) {
        this.tour = tour;
    }

    public GroupDiscountRule tour(Tour tour) {
        this.setTour(tour);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GroupDiscountRule)) {
            return false;
        }
        return getId() != null && getId().equals(((GroupDiscountRule) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "GroupDiscountRule{" +
            "id=" + getId() +
            ", minGuests=" + getMinGuests() +
            ", maxGuests=" + getMaxGuests() +
            ", discountPercent=" + getDiscountPercent() +
            ", active='" + getActive() + "'" +
            "}";
    }
}
