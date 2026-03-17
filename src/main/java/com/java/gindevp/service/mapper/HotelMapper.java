package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Agency;
import com.java.gindevp.domain.Hotel;
import com.java.gindevp.service.dto.AgencyDTO;
import com.java.gindevp.service.dto.HotelDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Hotel} and its DTO {@link HotelDTO}.
 */
@Mapper(componentModel = "spring")
public interface HotelMapper extends EntityMapper<HotelDTO, Hotel> {
    @Mapping(target = "agency", source = "agency", qualifiedByName = "agencyName")
    HotelDTO toDto(Hotel s);

    @Named("agencyName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    AgencyDTO toDtoAgencyName(Agency agency);
}
