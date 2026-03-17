package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Airline;
import com.java.gindevp.domain.Flight;
import com.java.gindevp.service.dto.AirlineDTO;
import com.java.gindevp.service.dto.FlightDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Flight} and its DTO {@link FlightDTO}.
 */
@Mapper(componentModel = "spring")
public interface FlightMapper extends EntityMapper<FlightDTO, Flight> {
    @Mapping(target = "airline", source = "airline", qualifiedByName = "airlineName")
    FlightDTO toDto(Flight s);

    @Named("airlineName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    AirlineDTO toDtoAirlineName(Airline airline);
}
