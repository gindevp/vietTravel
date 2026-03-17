package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Hotel;
import com.java.gindevp.domain.HotelRoom;
import com.java.gindevp.service.dto.HotelDTO;
import com.java.gindevp.service.dto.HotelRoomDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link HotelRoom} and its DTO {@link HotelRoomDTO}.
 */
@Mapper(componentModel = "spring")
public interface HotelRoomMapper extends EntityMapper<HotelRoomDTO, HotelRoom> {
    @Mapping(target = "hotel", source = "hotel", qualifiedByName = "hotelName")
    HotelRoomDTO toDto(HotelRoom s);

    @Named("hotelName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    HotelDTO toDtoHotelName(Hotel hotel);
}
