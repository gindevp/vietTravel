package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Booking;
import com.java.gindevp.domain.BookingStatusHistory;
import com.java.gindevp.domain.User;
import com.java.gindevp.service.dto.BookingDTO;
import com.java.gindevp.service.dto.BookingStatusHistoryDTO;
import com.java.gindevp.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link BookingStatusHistory} and its DTO {@link BookingStatusHistoryDTO}.
 */
@Mapper(componentModel = "spring")
public interface BookingStatusHistoryMapper extends EntityMapper<BookingStatusHistoryDTO, BookingStatusHistory> {
    @Mapping(target = "booking", source = "booking", qualifiedByName = "bookingBookingCode")
    @Mapping(target = "changedBy", source = "changedBy", qualifiedByName = "userLogin")
    BookingStatusHistoryDTO toDto(BookingStatusHistory s);

    @Named("bookingBookingCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "bookingCode", source = "bookingCode")
    BookingDTO toDtoBookingBookingCode(Booking booking);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);
}
