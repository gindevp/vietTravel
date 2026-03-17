package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Booking;
import com.java.gindevp.domain.Tour;
import com.java.gindevp.domain.TourReview;
import com.java.gindevp.domain.User;
import com.java.gindevp.service.dto.BookingDTO;
import com.java.gindevp.service.dto.TourDTO;
import com.java.gindevp.service.dto.TourReviewDTO;
import com.java.gindevp.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TourReview} and its DTO {@link TourReviewDTO}.
 */
@Mapper(componentModel = "spring")
public interface TourReviewMapper extends EntityMapper<TourReviewDTO, TourReview> {
    @Mapping(target = "booking", source = "booking", qualifiedByName = "bookingBookingCode")
    @Mapping(target = "tour", source = "tour", qualifiedByName = "tourName")
    @Mapping(target = "reviewer", source = "reviewer", qualifiedByName = "userLogin")
    TourReviewDTO toDto(TourReview s);

    @Named("bookingBookingCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "bookingCode", source = "bookingCode")
    BookingDTO toDtoBookingBookingCode(Booking booking);

    @Named("tourName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    TourDTO toDtoTourName(Tour tour);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);
}
