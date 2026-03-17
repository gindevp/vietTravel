package com.java.gindevp.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * A DTO for the {@link com.java.gindevp.domain.GroupDiscountRule} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class GroupDiscountRuleDTO implements Serializable {

    private Long id;

    @NotNull
    @Min(value = 1)
    private Integer minGuests;

    @Min(value = 1)
    private Integer maxGuests;

    @NotNull
    @DecimalMin(value = "0")
    @DecimalMax(value = "100")
    private BigDecimal discountPercent;

    @NotNull
    private Boolean active;

    @NotNull
    private TourDTO tour;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getMinGuests() {
        return minGuests;
    }

    public void setMinGuests(Integer minGuests) {
        this.minGuests = minGuests;
    }

    public Integer getMaxGuests() {
        return maxGuests;
    }

    public void setMaxGuests(Integer maxGuests) {
        this.maxGuests = maxGuests;
    }

    public BigDecimal getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(BigDecimal discountPercent) {
        this.discountPercent = discountPercent;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public TourDTO getTour() {
        return tour;
    }

    public void setTour(TourDTO tour) {
        this.tour = tour;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GroupDiscountRuleDTO)) {
            return false;
        }

        GroupDiscountRuleDTO groupDiscountRuleDTO = (GroupDiscountRuleDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, groupDiscountRuleDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "GroupDiscountRuleDTO{" +
            "id=" + getId() +
            ", minGuests=" + getMinGuests() +
            ", maxGuests=" + getMaxGuests() +
            ", discountPercent=" + getDiscountPercent() +
            ", active='" + getActive() + "'" +
            ", tour=" + getTour() +
            "}";
    }
}
