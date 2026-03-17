package com.java.gindevp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;

/**
 * A TourItineraryDay.
 */
@Entity
@Table(name = "tour_itinerary_day")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TourItineraryDay implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Min(value = 1)
    @Column(name = "day_number", nullable = false)
    private Integer dayNumber;

    @NotNull
    @Size(max = 255)
    @Column(name = "title", length = 255, nullable = false)
    private String title;

    @Lob
    @Column(name = "description", nullable = false)
    private String description;

    @Size(max = 255)
    @Column(name = "meals", length = 255)
    private String meals;

    @Size(max = 255)
    @Column(name = "accommodation", length = 255)
    private String accommodation;

    @Lob
    @Column(name = "image")
    private byte[] image;

    @Column(name = "image_content_type")
    private String imageContentType;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "agency", "createdBy" }, allowSetters = true)
    private Tour tour;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TourItineraryDay id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getDayNumber() {
        return this.dayNumber;
    }

    public TourItineraryDay dayNumber(Integer dayNumber) {
        this.setDayNumber(dayNumber);
        return this;
    }

    public void setDayNumber(Integer dayNumber) {
        this.dayNumber = dayNumber;
    }

    public String getTitle() {
        return this.title;
    }

    public TourItineraryDay title(String title) {
        this.setTitle(title);
        return this;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return this.description;
    }

    public TourItineraryDay description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMeals() {
        return this.meals;
    }

    public TourItineraryDay meals(String meals) {
        this.setMeals(meals);
        return this;
    }

    public void setMeals(String meals) {
        this.meals = meals;
    }

    public String getAccommodation() {
        return this.accommodation;
    }

    public TourItineraryDay accommodation(String accommodation) {
        this.setAccommodation(accommodation);
        return this;
    }

    public void setAccommodation(String accommodation) {
        this.accommodation = accommodation;
    }

    public byte[] getImage() {
        return this.image;
    }

    public TourItineraryDay image(byte[] image) {
        this.setImage(image);
        return this;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public String getImageContentType() {
        return this.imageContentType;
    }

    public TourItineraryDay imageContentType(String imageContentType) {
        this.imageContentType = imageContentType;
        return this;
    }

    public void setImageContentType(String imageContentType) {
        this.imageContentType = imageContentType;
    }

    public Tour getTour() {
        return this.tour;
    }

    public void setTour(Tour tour) {
        this.tour = tour;
    }

    public TourItineraryDay tour(Tour tour) {
        this.setTour(tour);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TourItineraryDay)) {
            return false;
        }
        return getId() != null && getId().equals(((TourItineraryDay) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TourItineraryDay{" +
            "id=" + getId() +
            ", dayNumber=" + getDayNumber() +
            ", title='" + getTitle() + "'" +
            ", description='" + getDescription() + "'" +
            ", meals='" + getMeals() + "'" +
            ", accommodation='" + getAccommodation() + "'" +
            ", image='" + getImage() + "'" +
            ", imageContentType='" + getImageContentType() + "'" +
            "}";
    }
}
