package com.java.gindevp.domain;

import com.java.gindevp.domain.enumeration.PaymentMethod;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;

/**
 * Cấu hình phương thức thanh toán (bật/tắt + hiển thị).
 */
@Entity
@Table(name = "payment_method_config")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PaymentMethodConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "method", length = 50, nullable = false, unique = true)
    private PaymentMethod method;

    @NotNull
    @Size(max = 255)
    @Column(name = "display_name", length = 255, nullable = false)
    private String displayName;

    @Lob
    @Column(name = "description")
    private String description;

    @Size(max = 20)
    @Column(name = "icon", length = 20)
    private String icon;

    @NotNull
    @Column(name = "active", nullable = false)
    private Boolean active;

    @NotNull
    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder;

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PaymentMethod getMethod() {
        return this.method;
    }

    public void setMethod(PaymentMethod method) {
        this.method = method;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public Boolean getActive() {
        return this.active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Integer getSortOrder() {
        return this.sortOrder;
    }

    public void setSortOrder(Integer sortOrder) {
        this.sortOrder = sortOrder;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PaymentMethodConfig)) {
            return false;
        }
        return getId() != null && getId().equals(((PaymentMethodConfig) o).getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return (
            "PaymentMethodConfig{" +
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
