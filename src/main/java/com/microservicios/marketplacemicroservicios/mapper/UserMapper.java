package com.microservicios.marketplacemicroservicios.mapper;


import com.microservicios.marketplacemicroservicios.dto.UserDTO;
import com.microservicios.marketplacemicroservicios.model.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "creationDate", ignore = true)
    User toEntity(UserDTO dto);

    UserDTO toDTO(User entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "creationDate", ignore = true)
    void updateEntity(@MappingTarget User entity, UserDTO dto);

    @AfterMapping
    default void applyDefaults(@MappingTarget User entity) {
        if (entity.getActive() == null) {
            entity.setActive(1);
        }
    }
}
