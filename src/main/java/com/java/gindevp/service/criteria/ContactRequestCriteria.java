package com.java.gindevp.service.criteria;

import com.java.gindevp.domain.enumeration.ContactStatus;
import com.java.gindevp.domain.enumeration.ContactType;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.java.gindevp.domain.ContactRequest} entity. This class is used
 * in {@link com.java.gindevp.web.rest.ContactRequestResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /contact-requests?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ContactRequestCriteria implements Serializable, Criteria {

    /**
     * Class for filtering ContactType
     */
    public static class ContactTypeFilter extends Filter<ContactType> {

        public ContactTypeFilter() {}

        public ContactTypeFilter(ContactTypeFilter filter) {
            super(filter);
        }

        @Override
        public ContactTypeFilter copy() {
            return new ContactTypeFilter(this);
        }
    }

    /**
     * Class for filtering ContactStatus
     */
    public static class ContactStatusFilter extends Filter<ContactStatus> {

        public ContactStatusFilter() {}

        public ContactStatusFilter(ContactStatusFilter filter) {
            super(filter);
        }

        @Override
        public ContactStatusFilter copy() {
            return new ContactStatusFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter fullName;

    private StringFilter email;

    private StringFilter phone;

    private StringFilter subject;

    private ContactTypeFilter contactType;

    private ContactStatusFilter status;

    private InstantFilter respondedAt;

    private LongFilter customerId;

    private LongFilter handledById;

    private Boolean distinct;

    public ContactRequestCriteria() {}

    public ContactRequestCriteria(ContactRequestCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.fullName = other.optionalFullName().map(StringFilter::copy).orElse(null);
        this.email = other.optionalEmail().map(StringFilter::copy).orElse(null);
        this.phone = other.optionalPhone().map(StringFilter::copy).orElse(null);
        this.subject = other.optionalSubject().map(StringFilter::copy).orElse(null);
        this.contactType = other.optionalContactType().map(ContactTypeFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(ContactStatusFilter::copy).orElse(null);
        this.respondedAt = other.optionalRespondedAt().map(InstantFilter::copy).orElse(null);
        this.customerId = other.optionalCustomerId().map(LongFilter::copy).orElse(null);
        this.handledById = other.optionalHandledById().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ContactRequestCriteria copy() {
        return new ContactRequestCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getFullName() {
        return fullName;
    }

    public Optional<StringFilter> optionalFullName() {
        return Optional.ofNullable(fullName);
    }

    public StringFilter fullName() {
        if (fullName == null) {
            setFullName(new StringFilter());
        }
        return fullName;
    }

    public void setFullName(StringFilter fullName) {
        this.fullName = fullName;
    }

    public StringFilter getEmail() {
        return email;
    }

    public Optional<StringFilter> optionalEmail() {
        return Optional.ofNullable(email);
    }

    public StringFilter email() {
        if (email == null) {
            setEmail(new StringFilter());
        }
        return email;
    }

    public void setEmail(StringFilter email) {
        this.email = email;
    }

    public StringFilter getPhone() {
        return phone;
    }

    public Optional<StringFilter> optionalPhone() {
        return Optional.ofNullable(phone);
    }

    public StringFilter phone() {
        if (phone == null) {
            setPhone(new StringFilter());
        }
        return phone;
    }

    public void setPhone(StringFilter phone) {
        this.phone = phone;
    }

    public StringFilter getSubject() {
        return subject;
    }

    public Optional<StringFilter> optionalSubject() {
        return Optional.ofNullable(subject);
    }

    public StringFilter subject() {
        if (subject == null) {
            setSubject(new StringFilter());
        }
        return subject;
    }

    public void setSubject(StringFilter subject) {
        this.subject = subject;
    }

    public ContactTypeFilter getContactType() {
        return contactType;
    }

    public Optional<ContactTypeFilter> optionalContactType() {
        return Optional.ofNullable(contactType);
    }

    public ContactTypeFilter contactType() {
        if (contactType == null) {
            setContactType(new ContactTypeFilter());
        }
        return contactType;
    }

    public void setContactType(ContactTypeFilter contactType) {
        this.contactType = contactType;
    }

    public ContactStatusFilter getStatus() {
        return status;
    }

    public Optional<ContactStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public ContactStatusFilter status() {
        if (status == null) {
            setStatus(new ContactStatusFilter());
        }
        return status;
    }

    public void setStatus(ContactStatusFilter status) {
        this.status = status;
    }

    public InstantFilter getRespondedAt() {
        return respondedAt;
    }

    public Optional<InstantFilter> optionalRespondedAt() {
        return Optional.ofNullable(respondedAt);
    }

    public InstantFilter respondedAt() {
        if (respondedAt == null) {
            setRespondedAt(new InstantFilter());
        }
        return respondedAt;
    }

    public void setRespondedAt(InstantFilter respondedAt) {
        this.respondedAt = respondedAt;
    }

    public LongFilter getCustomerId() {
        return customerId;
    }

    public Optional<LongFilter> optionalCustomerId() {
        return Optional.ofNullable(customerId);
    }

    public LongFilter customerId() {
        if (customerId == null) {
            setCustomerId(new LongFilter());
        }
        return customerId;
    }

    public void setCustomerId(LongFilter customerId) {
        this.customerId = customerId;
    }

    public LongFilter getHandledById() {
        return handledById;
    }

    public Optional<LongFilter> optionalHandledById() {
        return Optional.ofNullable(handledById);
    }

    public LongFilter handledById() {
        if (handledById == null) {
            setHandledById(new LongFilter());
        }
        return handledById;
    }

    public void setHandledById(LongFilter handledById) {
        this.handledById = handledById;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final ContactRequestCriteria that = (ContactRequestCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(fullName, that.fullName) &&
            Objects.equals(email, that.email) &&
            Objects.equals(phone, that.phone) &&
            Objects.equals(subject, that.subject) &&
            Objects.equals(contactType, that.contactType) &&
            Objects.equals(status, that.status) &&
            Objects.equals(respondedAt, that.respondedAt) &&
            Objects.equals(customerId, that.customerId) &&
            Objects.equals(handledById, that.handledById) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, fullName, email, phone, subject, contactType, status, respondedAt, customerId, handledById, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ContactRequestCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalFullName().map(f -> "fullName=" + f + ", ").orElse("") +
            optionalEmail().map(f -> "email=" + f + ", ").orElse("") +
            optionalPhone().map(f -> "phone=" + f + ", ").orElse("") +
            optionalSubject().map(f -> "subject=" + f + ", ").orElse("") +
            optionalContactType().map(f -> "contactType=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalRespondedAt().map(f -> "respondedAt=" + f + ", ").orElse("") +
            optionalCustomerId().map(f -> "customerId=" + f + ", ").orElse("") +
            optionalHandledById().map(f -> "handledById=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
