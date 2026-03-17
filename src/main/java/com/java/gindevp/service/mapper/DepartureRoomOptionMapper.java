package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.DepartureRoomOption;
import com.java.gindevp.domain.HotelRoom;
import com.java.gindevp.domain.TourDeparture;
import com.java.gindevp.service.dto.DepartureRoomOptionDTO;
import com.java.gindevp.service.dto.HotelRoomDTO;
import com.java.gindevp.service.dto.TourDepartureDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DepartureRoomOption} and its DTO {@link DepartureRoomOptionDTO}.
 */
@Mapper(componentModel = "spring")
public interface DepartureRoomOptionMapper extends EntityMapper<DepartureRoomOptionDTO, DepartureRoomOption> {
    @Mapping(target = "departure", source = "departure", qualifiedByName = "tourDepartureDepartureDate")
    @Mapping(target = "hotelRoom", source = "hotelRoom", qualifiedByName = "hotelRoomRoomName")
    DepartureRoomOptionDTO toDto(DepartureRoomOption s);

    @Named("tourDepartureDepartureDate")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "departureDate", source = "departureDate")
    TourDepartureDTO toDtoTourDepartureDepartureDate(TourDeparture tourDeparture);

    @Named("hotelRoomRoomName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "roomName", source = "roomName")
    HotelRoomDTO toDtoHotelRoomRoomName(HotelRoom hotelRoom);
}
