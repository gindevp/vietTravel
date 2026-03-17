package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Tour;
import com.java.gindevp.domain.TourImage;
import com.java.gindevp.service.dto.TourDTO;
import com.java.gindevp.service.dto.TourImageDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TourImage} and its DTO {@link TourImageDTO}.
 */
@Mapper(componentModel = "spring")
public interface TourImageMapper extends EntityMapper<TourImageDTO, TourImage> {
    @Mapping(target = "tour", source = "tour", qualifiedByName = "tourName")
    TourImageDTO toDto(TourImage s);

    @Named("tourName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    TourDTO toDtoTourName(Tour tour);
}
