package com.java.gindevp.service.dto;

import com.java.gindevp.domain.enumeration.PaymentMethod;
import com.java.gindevp.domain.enumeration.PaymentStatus;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.java.gindevp.domain.Payment} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PaymentDTO implements Serializable {

    private Long id;

    @NotNull
    private PaymentMethod method;

    @Size(max = 100)
    private String providerTransactionRef;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal amount;

    private Instant paidAt;

    @NotNull
    private PaymentStatus status;

    @Lob
    private String gatewayResponse;

    @NotNull
    private BookingDTO booking;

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

    public String getProviderTransactionRef() {
        return providerTransactionRef;
    }

    public void setProviderTransactionRef(String providerTransactionRef) {
        this.providerTransactionRef = providerTransactionRef;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Instant getPaidAt() {
        return paidAt;
    }

    public void setPaidAt(Instant paidAt) {
        this.paidAt = paidAt;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public String getGatewayResponse() {
        return gatewayResponse;
    }

    public void setGatewayResponse(String gatewayResponse) {
        this.gatewayResponse = gatewayResponse;
    }

    public BookingDTO getBooking() {
        return booking;
    }

    public void setBooking(BookingDTO booking) {
        this.booking = booking;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PaymentDTO)) {
            return false;
        }

        PaymentDTO paymentDTO = (PaymentDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, paymentDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PaymentDTO{" +
            "id=" + getId() +
            ", method='" + getMethod() + "'" +
            ", providerTransactionRef='" + getProviderTransactionRef() + "'" +
            ", amount=" + getAmount() +
            ", paidAt='" + getPaidAt() + "'" +
            ", status='" + getStatus() + "'" +
            ", gatewayResponse='" + getGatewayResponse() + "'" +
            ", booking=" + getBooking() +
            "}";
    }
}
