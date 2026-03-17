package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Agency;
import com.java.gindevp.domain.Banner;
import com.java.gindevp.domain.User;
import com.java.gindevp.service.dto.AgencyDTO;
import com.java.gindevp.service.dto.BannerDTO;
import com.java.gindevp.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Banner} and its DTO {@link BannerDTO}.
 */
@Mapper(componentModel = "spring")
public interface BannerMapper extends EntityMapper<BannerDTO, Banner> {
    @Mapping(target = "agency", source = "agency", qualifiedByName = "agencyName")
    @Mapping(target = "createdBy", source = "createdBy", qualifiedByName = "userLogin")
    BannerDTO toDto(Banner s);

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
