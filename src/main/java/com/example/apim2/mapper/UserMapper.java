package com.example.apim2.mapper;


import com.example.apim2.entity.UserEntity;
import dto.acountapi.User;


public class UserMapper {

    public static User toDto(final UserEntity entity) {
        if (entity == null) {
            return null;
        }
        var dto = new User();
        dto.setId(entity.getId());
        dto.setUsername(entity.getUsername());
        dto.setEmail(entity.getEmail());
        // NE PAS mapper le password pour la sécurité !
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setActive(entity.getActive());
        return dto;
    }

    public static UserEntity toEntity(final User dto) {
        if (dto == null) {
            return null;
        }
        var entity = new UserEntity();
        entity.setId(dto.getId());
        entity.setUsername(dto.getUsername());
        entity.setEmail(dto.getEmail());
        entity.setPassword(dto.getPassword());
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setActive(dto.isActive());
        return entity;
    }
}