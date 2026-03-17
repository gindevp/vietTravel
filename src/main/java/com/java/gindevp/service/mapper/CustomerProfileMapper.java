package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.CustomerProfile;
import com.java.gindevp.domain.User;
import com.java.gindevp.service.dto.CustomerProfileDTO;
import com.java.gindevp.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link CustomerProfile} and its DTO {@link CustomerProfileDTO}.
 */
@Mapper(componentModel = "spring")
public interface CustomerProfileMapper extends EntityMapper<CustomerProfileDTO, CustomerProfile> {
    @Mapping(target = "user", source = "user", qualifiedByName = "userLogin")
    CustomerProfileDTO toDto(CustomerProfile s);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);
}
