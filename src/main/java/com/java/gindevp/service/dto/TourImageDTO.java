package com.java.gindevp.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.java.gindevp.domain.TourImage} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TourImageDTO implements Serializable {

    private Long id;

    @Lob
    private byte[] image;

    private String imageContentType;

    @Size(max = 255)
    private String caption;

    @NotNull
    @Min(value = 0)
    private Integer sortOrder;

    @NotNull
    private TourDTO tour;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getCaption() {
        return caption;
    }

    public void setCaption(String caption) {
        this.caption = caption;
    }

    public Integer getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(Integer sortOrder) {
        this.sortOrder = sortOrder;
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
        if (!(o instanceof TourImageDTO)) {
            return false;
        }

        TourImageDTO tourImageDTO = (TourImageDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, tourImageDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TourImageDTO{" +
            "id=" + getId() +
            ", image='" + getImage() + "'" +
            ", caption='" + getCaption() + "'" +
            ", sortOrder=" + getSortOrder() +
            ", tour=" + getTour() +
            "}";
    }
}
