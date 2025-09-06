package com.example.vecindario_api.controller;

import com.example.vecindario_api.dto.CommunityDto;
import com.example.vecindario_api.dto.CreateCommunityDto;
import com.example.vecindario_api.service.CommunityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/communities")
@RequiredArgsConstructor
public class CommunityController {

    private final CommunityService communityService;

    @PostMapping
    public ResponseEntity<CommunityDto> createCommunity(@Valid @RequestBody CreateCommunityDto createDto) {
        CommunityDto createdCommunity = communityService.createCommunity(createDto);
        return new ResponseEntity<>(createdCommunity, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CommunityDto>> getAllCommunities() {
        List<CommunityDto> communities = communityService.getAllCommunities();
        return ResponseEntity.ok(communities);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CommunityDto> getCommunityById(@PathVariable Long id) {
        CommunityDto community = communityService.getCommunityById(id);
        return ResponseEntity.ok(community);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CommunityDto> updateCommunity(@PathVariable Long id, @Valid @RequestBody CreateCommunityDto updateDto) {
        CommunityDto updatedCommunity = communityService.updateCommunity(id, updateDto);
        return ResponseEntity.ok(updatedCommunity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCommunity(@PathVariable Long id) {
        communityService.deleteCommunity(id);
        return ResponseEntity.noContent().build();
    }
}
