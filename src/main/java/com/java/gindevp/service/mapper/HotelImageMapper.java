package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Hotel;
import com.java.gindevp.domain.HotelImage;
import com.java.gindevp.service.dto.HotelDTO;
import com.java.gindevp.service.dto.HotelImageDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link HotelImage} and its DTO {@link HotelImageDTO}.
 */
@Mapper(componentModel = "spring")
public interface HotelImageMapper extends EntityMapper<HotelImageDTO, HotelImage> {
    @Mapping(target = "hotel", source = "hotel", qualifiedByName = "hotelName")
    HotelImageDTO toDto(HotelImage s);

    @Named("hotelName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    HotelDTO toDtoHotelName(Hotel hotel);
}
