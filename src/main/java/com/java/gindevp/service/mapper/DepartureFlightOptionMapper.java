package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.DepartureFlightOption;
import com.java.gindevp.domain.FlightFare;
import com.java.gindevp.domain.TourDeparture;
import com.java.gindevp.service.dto.DepartureFlightOptionDTO;
import com.java.gindevp.service.dto.FlightFareDTO;
import com.java.gindevp.service.dto.TourDepartureDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DepartureFlightOption} and its DTO {@link DepartureFlightOptionDTO}.
 */
@Mapper(componentModel = "spring")
public interface DepartureFlightOptionMapper extends EntityMapper<DepartureFlightOptionDTO, DepartureFlightOption> {
    @Mapping(target = "departure", source = "departure", qualifiedByName = "tourDepartureDepartureDate")
    @Mapping(target = "flightFare", source = "flightFare", qualifiedByName = "flightFareCabinClass")
    DepartureFlightOptionDTO toDto(DepartureFlightOption s);

    @Named("tourDepartureDepartureDate")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "departureDate", source = "departureDate")
    TourDepartureDTO toDtoTourDepartureDepartureDate(TourDeparture tourDeparture);

    @Named("flightFareCabinClass")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "cabinClass", source = "cabinClass")
    FlightFareDTO toDtoFlightFareCabinClass(FlightFare flightFare);
}
