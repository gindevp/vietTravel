package com.java.gindevp.service.dto;

import com.java.gindevp.domain.enumeration.PaymentMethod;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.java.gindevp.domain.PaymentMethodConfig} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PaymentMethodConfigDTO implements Serializable {

    private Long id;

    @NotNull
    private PaymentMethod method;

    @NotNull
    @Size(max = 255)
    private String displayName;

    private String description;

    @Size(max = 20)
    private String icon;

    @NotNull
    private Boolean active;

    @NotNull
    private Integer sortOrder;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public void setMethod(PaymentMethod method) {
        this.method = method;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Integer getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(Integer sortOrder) {
        this.sortOrder = sortOrder;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PaymentMethodConfigDTO)) {
            return false;
        }
        PaymentMethodConfigDTO that = (PaymentMethodConfigDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    @Override
    public String toString() {
        return (
            "PaymentMethodConfigDTO{" +
            "id=" +
            getId() +
            ", method='" +
            getMethod() +
            "'" +
            ", displayName='" +
            getDisplayName() +
            "'" +
            ", active='" +
            getActive() +
            "'" +
            ", sortOrder=" +
            getSortOrder() +
            "}"
        );
    }
}
