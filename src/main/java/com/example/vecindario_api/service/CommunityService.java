package com.example.vecindario_api.service;

import com.example.vecindario_api.dto.CommunityDto;
import com.example.vecindario_api.dto.CreateCommunityDto;
import com.example.vecindario_api.entity.Community;
import com.example.vecindario_api.exception.ResourceNotFoundException;
import com.example.vecindario_api.mapper.CommunityMapper;
import com.example.vecindario_api.repository.CommunityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommunityService {

    private final CommunityRepository communityRepository;
    private final CommunityMapper communityMapper;

    public List<CommunityDto> getAllCommunities() {
        return communityRepository.findAll()
                .stream()
                .map(communityMapper::toDto)
                .collect(Collectors.toList());
    }

    public CommunityDto getCommunityById(Long id) {
        Community community = communityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comunidad no encontrada con id: " + id));
        return communityMapper.toDto(community);
    }

    public CommunityDto createCommunity(CreateCommunityDto createDto) {
        Community community = communityMapper.toEntity(createDto);
        Community savedCommunity = communityRepository.save(community);
        return communityMapper.toDto(savedCommunity);
    }

    public CommunityDto updateCommunity(Long id, CreateCommunityDto updateDto) {
        Community existingCommunity = communityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comunidad no encontrada con id: " + id));

        communityMapper.updateFromDto(updateDto, existingCommunity);
        Community updatedCommunity = communityRepository.save(existingCommunity);
        return communityMapper.toDto(updatedCommunity);
    }

    public void deleteCommunity(Long id) {
        if (!communityRepository.existsById(id)) {
            throw new ResourceNotFoundException("Comunidad no encontrada con id: " + id);
        }
        communityRepository.deleteById(id);
    }
}
