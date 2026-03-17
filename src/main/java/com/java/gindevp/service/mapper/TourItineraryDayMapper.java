package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Tour;
import com.java.gindevp.domain.TourItineraryDay;
import com.java.gindevp.service.dto.TourDTO;
import com.java.gindevp.service.dto.TourItineraryDayDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TourItineraryDay} and its DTO {@link TourItineraryDayDTO}.
 */
@Mapper(componentModel = "spring")
public interface TourItineraryDayMapper extends EntityMapper<TourItineraryDayDTO, TourItineraryDay> {
    @Mapping(target = "tour", source = "tour", qualifiedByName = "tourName")
    TourItineraryDayDTO toDto(TourItineraryDay s);

    @Named("tourName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    TourDTO toDtoTourName(Tour tour);
}
