package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Agency;
import com.java.gindevp.domain.Tour;
import com.java.gindevp.domain.User;
import com.java.gindevp.service.dto.AgencyDTO;
import com.java.gindevp.service.dto.TourDTO;
import com.java.gindevp.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Tour} and its DTO {@link TourDTO}.
 */
@Mapper(componentModel = "spring")
public interface TourMapper extends EntityMapper<TourDTO, Tour> {
    @Mapping(target = "agency", source = "agency", qualifiedByName = "agencyName")
    @Mapping(target = "createdBy", source = "createdBy", qualifiedByName = "userLogin")
    TourDTO toDto(Tour s);

    @Named("agencyName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    AgencyDTO toDtoAgencyName(Agency agency);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);
}
