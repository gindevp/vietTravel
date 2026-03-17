package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Flight;
import com.java.gindevp.domain.FlightFare;
import com.java.gindevp.service.dto.FlightDTO;
import com.java.gindevp.service.dto.FlightFareDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link FlightFare} and its DTO {@link FlightFareDTO}.
 */
@Mapper(componentModel = "spring")
public interface FlightFareMapper extends EntityMapper<FlightFareDTO, FlightFare> {
    @Mapping(target = "flight", source = "flight", qualifiedByName = "flightFlightNumber")
    FlightFareDTO toDto(FlightFare s);

    @Named("flightFlightNumber")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "flightNumber", source = "flightNumber")
    FlightDTO toDtoFlightFlightNumber(Flight flight);
}
