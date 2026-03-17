package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.ReviewMedia;
import com.java.gindevp.domain.TourReview;
import com.java.gindevp.service.dto.ReviewMediaDTO;
import com.java.gindevp.service.dto.TourReviewDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ReviewMedia} and its DTO {@link ReviewMediaDTO}.
 */
@Mapper(componentModel = "spring")
public interface ReviewMediaMapper extends EntityMapper<ReviewMediaDTO, ReviewMedia> {
    @Mapping(target = "review", source = "review", qualifiedByName = "tourReviewRating")
    ReviewMediaDTO toDto(ReviewMedia s);

    @Named("tourReviewRating")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "rating", source = "rating")
    TourReviewDTO toDtoTourReviewRating(TourReview tourReview);
}
