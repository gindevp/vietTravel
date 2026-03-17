package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.ContactRequest;
import com.java.gindevp.domain.User;
import com.java.gindevp.service.dto.ContactRequestDTO;
import com.java.gindevp.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ContactRequest} and its DTO {@link ContactRequestDTO}.
 */
@Mapper(componentModel = "spring")
public interface ContactRequestMapper extends EntityMapper<ContactRequestDTO, ContactRequest> {
    @Mapping(target = "customer", source = "customer", qualifiedByName = "userLogin")
    @Mapping(target = "handledBy", source = "handledBy", qualifiedByName = "userLogin")
    ContactRequestDTO toDto(ContactRequest s);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);
}
