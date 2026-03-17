package com.java.gindevp.domain;

import com.java.gindevp.domain.enumeration.ContactStatus;
import com.java.gindevp.domain.enumeration.ContactType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;

/**
 * A ContactRequest.
 */
@Entity
@Table(name = "contact_request")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ContactRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 100)
    @Column(name = "full_name", length = 100, nullable = false)
    private String fullName;

    @NotNull
    @Size(max = 100)
    @Column(name = "email", length = 100, nullable = false)
    private String email;

    @Size(max = 20)
    @Column(name = "phone", length = 20)
    private String phone;

    @Size(max = 255)
    @Column(name = "subject", length = 255)
    private String subject;

    @Lob
    @Column(name = "message", nullable = false)
    private String message;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "contact_type", nullable = false)
    private ContactType contactType;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ContactStatus status;

    @Lob
    @Column(name = "response_text")
    private String responseText;

    @Column(name = "responded_at")
    private Instant respondedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    private User customer;

    @ManyToOne(fetch = FetchType.LAZY)
    private User handledBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ContactRequest id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return this.fullName;
    }

    public ContactRequest fullName(String fullName) {
        this.setFullName(fullName);
        return this;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return this.email;
    }

    public ContactRequest email(String email) {
        this.setEmail(email);
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return this.phone;
    }

    public ContactRequest phone(String phone) {
        this.setPhone(phone);
        return this;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getSubject() {
        return this.subject;
    }

    public ContactRequest subject(String subject) {
        this.setSubject(subject);
        return this;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMessage() {
        return this.message;
    }

    public ContactRequest message(String message) {
        this.setMessage(message);
        return this;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public ContactType getContactType() {
        return this.contactType;
    }

    public ContactRequest contactType(ContactType contactType) {
        this.setContactType(contactType);
        return this;
    }

    public void setContactType(ContactType contactType) {
        this.contactType = contactType;
    }

    public ContactStatus getStatus() {
        return this.status;
    }

    public ContactRequest status(ContactStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(ContactStatus status) {
        this.status = status;
    }

    public String getResponseText() {
        return this.responseText;
    }

    public ContactRequest responseText(String responseText) {
        this.setResponseText(responseText);
        return this;
    }

    public void setResponseText(String responseText) {
        this.responseText = responseText;
    }

    public Instant getRespondedAt() {
        return this.respondedAt;
    }

    public ContactRequest respondedAt(Instant respondedAt) {
        this.setRespondedAt(respondedAt);
        return this;
    }

    public void setRespondedAt(Instant respondedAt) {
        this.respondedAt = respondedAt;
    }

    public User getCustomer() {
        return this.customer;
    }

    public void setCustomer(User user) {
        this.customer = user;
    }

    public ContactRequest customer(User user) {
        this.setCustomer(user);
        return this;
    }

    public User getHandledBy() {
        return this.handledBy;
    }

    public void setHandledBy(User user) {
        this.handledBy = user;
    }

    public ContactRequest handledBy(User user) {
        this.setHandledBy(user);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ContactRequest)) {
            return false;
        }
        return getId() != null && getId().equals(((ContactRequest) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ContactRequest{" +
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
            "}";
    }
}
