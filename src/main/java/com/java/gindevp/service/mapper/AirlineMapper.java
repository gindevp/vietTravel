package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Agency;
import com.java.gindevp.domain.Airline;
import com.java.gindevp.service.dto.AgencyDTO;
import com.java.gindevp.service.dto.AirlineDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Airline} and its DTO {@link AirlineDTO}.
 */
@Mapper(componentModel = "spring")
public interface AirlineMapper extends EntityMapper<AirlineDTO, Airline> {
    @Mapping(target = "agency", source = "agency", qualifiedByName = "agencyName")
    AirlineDTO toDto(Airline s);

    @Named("agencyName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    AgencyDTO toDtoAgencyName(Agency agency);
}
