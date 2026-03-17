package com.java.gindevp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ContactRequestCriteriaTest {

    @Test
    void newContactRequestCriteriaHasAllFiltersNullTest() {
        var contactRequestCriteria = new ContactRequestCriteria();
        assertThat(contactRequestCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void contactRequestCriteriaFluentMethodsCreatesFiltersTest() {
        var contactRequestCriteria = new ContactRequestCriteria();

        setAllFilters(contactRequestCriteria);

        assertThat(contactRequestCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void contactRequestCriteriaCopyCreatesNullFilterTest() {
        var contactRequestCriteria = new ContactRequestCriteria();
        var copy = contactRequestCriteria.copy();

        assertThat(contactRequestCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(contactRequestCriteria)
        );
    }

    @Test
    void contactRequestCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var contactRequestCriteria = new ContactRequestCriteria();
        setAllFilters(contactRequestCriteria);

        var copy = contactRequestCriteria.copy();

        assertThat(contactRequestCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(contactRequestCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var contactRequestCriteria = new ContactRequestCriteria();

        assertThat(contactRequestCriteria).hasToString("ContactRequestCriteria{}");
    }

    private static void setAllFilters(ContactRequestCriteria contactRequestCriteria) {
        contactRequestCriteria.id();
        contactRequestCriteria.fullName();
        contactRequestCriteria.email();
        contactRequestCriteria.phone();
        contactRequestCriteria.subject();
        contactRequestCriteria.contactType();
        contactRequestCriteria.status();
        contactRequestCriteria.respondedAt();
        contactRequestCriteria.customerId();
        contactRequestCriteria.handledById();
        contactRequestCriteria.distinct();
    }

    private static Condition<ContactRequestCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getFullName()) &&
                condition.apply(criteria.getEmail()) &&
                condition.apply(criteria.getPhone()) &&
                condition.apply(criteria.getSubject()) &&
                condition.apply(criteria.getContactType()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getRespondedAt()) &&
                condition.apply(criteria.getCustomerId()) &&
                condition.apply(criteria.getHandledById()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ContactRequestCriteria> copyFiltersAre(
        ContactRequestCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getFullName(), copy.getFullName()) &&
                condition.apply(criteria.getEmail(), copy.getEmail()) &&
                condition.apply(criteria.getPhone(), copy.getPhone()) &&
                condition.apply(criteria.getSubject(), copy.getSubject()) &&
                condition.apply(criteria.getContactType(), copy.getContactType()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getRespondedAt(), copy.getRespondedAt()) &&
                condition.apply(criteria.getCustomerId(), copy.getCustomerId()) &&
                condition.apply(criteria.getHandledById(), copy.getHandledById()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
