package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Booking;
import com.java.gindevp.domain.DepartureFlightOption;
import com.java.gindevp.domain.DepartureRoomOption;
import com.java.gindevp.domain.Tour;
import com.java.gindevp.domain.TourDeparture;
import com.java.gindevp.domain.User;
import com.java.gindevp.service.dto.BookingDTO;
import com.java.gindevp.service.dto.DepartureFlightOptionDTO;
import com.java.gindevp.service.dto.DepartureRoomOptionDTO;
import com.java.gindevp.service.dto.TourDTO;
import com.java.gindevp.service.dto.TourDepartureDTO;
import com.java.gindevp.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Booking} and its DTO {@link BookingDTO}.
 */
@Mapper(componentModel = "spring")
public interface BookingMapper extends EntityMapper<BookingDTO, Booking> {
    @Mapping(target = "customer", source = "customer", qualifiedByName = "userLogin")
    @Mapping(target = "tour", source = "tour", qualifiedByName = "tourName")
    @Mapping(target = "departure", source = "departure", qualifiedByName = "tourDepartureDepartureDate")
    @Mapping(
        target = "selectedDepartureFlightOption",
        source = "selectedDepartureFlightOption",
        qualifiedByName = "departureFlightOptionId"
    )
    @Mapping(target = "selectedDepartureRoomOption", source = "selectedDepartureRoomOption", qualifiedByName = "departureRoomOptionId")
    BookingDTO toDto(Booking s);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);

    @Named("tourName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    TourDTO toDtoTourName(Tour tour);

    @Named("tourDepartureDepartureDate")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "departureDate", source = "departureDate")
    TourDepartureDTO toDtoTourDepartureDepartureDate(TourDeparture tourDeparture);

    @Named("departureFlightOptionId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    DepartureFlightOptionDTO toDtoDepartureFlightOptionId(DepartureFlightOption departureFlightOption);

    @Named("departureRoomOptionId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    DepartureRoomOptionDTO toDtoDepartureRoomOptionId(DepartureRoomOption departureRoomOption);
}
