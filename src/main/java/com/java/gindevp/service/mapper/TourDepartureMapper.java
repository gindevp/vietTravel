package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Tour;
import com.java.gindevp.domain.TourDeparture;
import com.java.gindevp.service.dto.TourDTO;
import com.java.gindevp.service.dto.TourDepartureDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TourDeparture} and its DTO {@link TourDepartureDTO}.
 */
@Mapper(componentModel = "spring")
public interface TourDepartureMapper extends EntityMapper<TourDepartureDTO, TourDeparture> {
    @Mapping(target = "tour", source = "tour", qualifiedByName = "tourName")
    TourDepartureDTO toDto(TourDeparture s);

    @Named("tourName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    TourDTO toDtoTourName(Tour tour);
}
