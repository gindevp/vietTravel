package com.java.gindevp.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.java.gindevp.domain.TourItineraryDay} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TourItineraryDayDTO implements Serializable {

    private Long id;

    @NotNull
    @Min(value = 1)
    private Integer dayNumber;

    @NotNull
    @Size(max = 255)
    private String title;

    @Lob
    private String description;

    @Size(max = 255)
    private String meals;

    @Size(max = 255)
    private String accommodation;

    @Lob
    private byte[] image;

    private String imageContentType;

    @NotNull
    private TourDTO tour;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getDayNumber() {
        return dayNumber;
    }

    public void setDayNumber(Integer dayNumber) {
        this.dayNumber = dayNumber;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMeals() {
        return meals;
    }

    public void setMeals(String meals) {
        this.meals = meals;
    }

    public String getAccommodation() {
        return accommodation;
    }

    public void setAccommodation(String accommodation) {
        this.accommodation = accommodation;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public String getImageContentType() {
        return imageContentType;
    }

    public void setImageContentType(String imageContentType) {
        this.imageContentType = imageContentType;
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
        if (!(o instanceof TourItineraryDayDTO)) {
            return false;
        }

        TourItineraryDayDTO tourItineraryDayDTO = (TourItineraryDayDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, tourItineraryDayDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TourItineraryDayDTO{" +
            "id=" + getId() +
            ", dayNumber=" + getDayNumber() +
            ", title='" + getTitle() + "'" +
            ", description='" + getDescription() + "'" +
            ", meals='" + getMeals() + "'" +
            ", accommodation='" + getAccommodation() + "'" +
            ", image='" + getImage() + "'" +
            ", tour=" + getTour() +
            "}";
    }
}
