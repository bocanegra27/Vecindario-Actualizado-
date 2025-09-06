package com.example.vecindario_api.controller;

import com.example.vecindario_api.dto.CreateNoticeDto;
import com.example.vecindario_api.dto.NoticeDto;
import com.example.vecindario_api.service.NoticeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notices")
@RequiredArgsConstructor
public class NoticeController {

    private final NoticeService noticeService;

    @PostMapping
    public ResponseEntity<NoticeDto> createNotice(@Valid @RequestBody CreateNoticeDto createDto, Authentication authentication) {
        String userEmail = authentication.getName(); // Obtenemos el email del usuario autenticado
        NoticeDto createdNotice = noticeService.createNotice(createDto, userEmail);
        return new ResponseEntity<>(createdNotice, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<NoticeDto>> getNoticesForMyCommunity(Authentication authentication) {
        String userEmail = authentication.getName();
        List<NoticeDto> notices = noticeService.getNoticesForUserCommunity(userEmail);
        return ResponseEntity.ok(notices);
    }

    @PutMapping("/{id}")
    public ResponseEntity<NoticeDto> updateNotice(@PathVariable("id") Long noticeId,
                                                  @Valid @RequestBody CreateNoticeDto updateDto,
                                                  Authentication authentication) {
        String userEmail = authentication.getName();
        NoticeDto updatedNotice = noticeService.updateNotice(noticeId, updateDto, userEmail);
        return ResponseEntity.ok(updatedNotice);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotice(@PathVariable("id") Long noticeId, Authentication authentication) {
        String userEmail = authentication.getName();
        noticeService.deleteNotice(noticeId, userEmail);
        return ResponseEntity.noContent().build();
    }
}