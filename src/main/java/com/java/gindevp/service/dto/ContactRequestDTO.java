package com.java.gindevp.service.dto;

import com.java.gindevp.domain.enumeration.ContactStatus;
import com.java.gindevp.domain.enumeration.ContactType;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.java.gindevp.domain.ContactRequest} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ContactRequestDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 100)
    private String fullName;

    @NotNull
    @Size(max = 100)
    private String email;

    @Size(max = 20)
    private String phone;

    @Size(max = 255)
    private String subject;

    @Lob
    private String message;

    @NotNull
    private ContactType contactType;

    @NotNull
    private ContactStatus status;

    @Lob
    private String responseText;

    private Instant respondedAt;

    private UserDTO customer;

    private UserDTO handledBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public ContactType getContactType() {
        return contactType;
    }

    public void setContactType(ContactType contactType) {
        this.contactType = contactType;
    }

    public ContactStatus getStatus() {
        return status;
    }

    public void setStatus(ContactStatus status) {
        this.status = status;
    }

    public String getResponseText() {
        return responseText;
    }

    public void setResponseText(String responseText) {
        this.responseText = responseText;
    }

    public Instant getRespondedAt() {
        return respondedAt;
    }

    public void setRespondedAt(Instant respondedAt) {
        this.respondedAt = respondedAt;
    }

    public UserDTO getCustomer() {
        return customer;
    }

    public void setCustomer(UserDTO customer) {
        this.customer = customer;
    }

    public UserDTO getHandledBy() {
        return handledBy;
    }

    public void setHandledBy(UserDTO handledBy) {
        this.handledBy = handledBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ContactRequestDTO)) {
            return false;
        }

        ContactRequestDTO contactRequestDTO = (ContactRequestDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, contactRequestDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ContactRequestDTO{" +
            "id=" + getId() +
            ", fullName='" + getFullName() + "'" +
            ", email='" + getEmail() + "'" +
            ", phone='" + getPhone() + "'" +
            ", subject='" + getSubject() + "'" +
            ", message='" + getMessage() + "'" +
            ", contactType='" + getContactType() + "'" +
            ", status='" + getStatus() + "'" +
            ", responseText='" + getResponseText() + "'" +
            ", respondedAt='" + getRespondedAt() + "'" +
            ", customer=" + getCustomer() +
            ", handledBy=" + getHandledBy() +
            "}";
    }
}
