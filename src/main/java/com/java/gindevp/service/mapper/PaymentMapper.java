package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Booking;
import com.java.gindevp.domain.Payment;
import com.java.gindevp.service.dto.BookingDTO;
import com.java.gindevp.service.dto.PaymentDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Payment} and its DTO {@link PaymentDTO}.
 */
@Mapper(componentModel = "spring")
public interface PaymentMapper extends EntityMapper<PaymentDTO, Payment> {
    @Mapping(target = "booking", source = "booking", qualifiedByName = "bookingBookingCode")
    PaymentDTO toDto(Payment s);

    @Named("bookingBookingCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "bookingCode", source = "bookingCode")
    BookingDTO toDtoBookingBookingCode(Booking booking);
}
