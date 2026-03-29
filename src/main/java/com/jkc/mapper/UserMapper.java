package com.jkc.mapper;

import com.jkc.dtos.UserDTO;
import com.jkc.entities.Users;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    Users toEntity(UserDTO userDTO);

    UserDTO toDto(Users users);
}
