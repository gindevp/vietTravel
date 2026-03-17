package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Favorite;
import com.java.gindevp.domain.Tour;
import com.java.gindevp.domain.User;
import com.java.gindevp.service.dto.FavoriteDTO;
import com.java.gindevp.service.dto.TourDTO;
import com.java.gindevp.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Favorite} and its DTO {@link FavoriteDTO}.
 */
@Mapper(componentModel = "spring")
public interface FavoriteMapper extends EntityMapper<FavoriteDTO, Favorite> {
    @Mapping(target = "customer", source = "customer", qualifiedByName = "userLogin")
    @Mapping(target = "tour", source = "tour", qualifiedByName = "tourName")
    FavoriteDTO toDto(Favorite s);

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
}
