package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Agency;
import com.java.gindevp.domain.User;
import com.java.gindevp.service.dto.AgencyDTO;
import com.java.gindevp.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Agency} and its DTO {@link AgencyDTO}.
 */
@Mapper(componentModel = "spring")
public interface AgencyMapper extends EntityMapper<AgencyDTO, Agency> {
    @Mapping(target = "owner", source = "owner", qualifiedByName = "userLogin")
    AgencyDTO toDto(Agency s);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);
}
