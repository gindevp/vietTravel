package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Booking;
import com.java.gindevp.domain.Passenger;
import com.java.gindevp.service.dto.BookingDTO;
import com.java.gindevp.service.dto.PassengerDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Passenger} and its DTO {@link PassengerDTO}.
 */
@Mapper(componentModel = "spring")
public interface PassengerMapper extends EntityMapper<PassengerDTO, Passenger> {
    @Mapping(target = "booking", source = "booking", qualifiedByName = "bookingBookingCode")
    PassengerDTO toDto(Passenger s);

    @Named("bookingBookingCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "bookingCode", source = "bookingCode")
    BookingDTO toDtoBookingBookingCode(Booking booking);
}
