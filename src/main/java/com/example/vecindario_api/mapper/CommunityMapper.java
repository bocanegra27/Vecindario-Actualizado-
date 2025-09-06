package com.example.vecindario_api.mapper;

import com.example.vecindario_api.dto.CommunityDto;
import com.example.vecindario_api.dto.CreateCommunityDto;
import com.example.vecindario_api.entity.Community;
import org.springframework.stereotype.Component;

@Component
public class CommunityMapper {

    // Convierte de Entidad a DTO
    public CommunityDto toDto(Community community) {
        if (community == null) {
            return null;
        }
        return new CommunityDto(
                community.getId(),
                community.getName(),
                community.getAddress()
        );
    }

    // Convierte de CreateCommunityDto a Entidad
    public Community toEntity(CreateCommunityDto createDto) {
        if (createDto == null) {
            return null;
        }
        Community community = new Community();
        community.setName(createDto.getName());
        community.setAddress(createDto.getAddress());
        return community;
    }

    // Actualiza una Entidad existente desde un DTO
    public void updateFromDto(CreateCommunityDto dto, Community entity) {
        if (dto == null || entity == null) {
            return;
        }
        entity.setName(dto.getName());
        entity.setAddress(dto.getAddress());
    }
}
