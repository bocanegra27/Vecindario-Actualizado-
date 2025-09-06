package com.example.vecindario_api.mapper;

import com.example.vecindario_api.dto.CreateNoticeDto;
import com.example.vecindario_api.dto.NoticeDto;
import com.example.vecindario_api.entity.Notice;
import org.springframework.stereotype.Component;

@Component
public class NoticeMapper {

    public NoticeDto toDto(Notice notice) {
        if (notice == null) {
            return null;
        }

        NoticeDto dto = new NoticeDto();
        dto.setId(notice.getId());
        dto.setTitle(notice.getTitle());
        dto.setContent(notice.getContent());
        dto.setCategory(notice.getCategory());
        dto.setStatus(notice.getStatus());
        dto.setCreatedAt(notice.getCreatedAt());

        if (notice.getAuthor() != null) {
            dto.setAuthorId(notice.getAuthor().getId());
            dto.setAuthorName(notice.getAuthor().getName());
        }

        return dto;
    }

    public Notice toEntity(CreateNoticeDto createDto) {
        if (createDto == null) {
            return null;
        }

        return Notice.builder()
                .title(createDto.getTitle())
                .content(createDto.getContent())
                .category(createDto.getCategory())
                .status(createDto.getStatus())
                .build();
    }
}
