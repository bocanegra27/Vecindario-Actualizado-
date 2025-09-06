package com.example.vecindario_api.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class NoticeDto {
    private Long id;
    private String title;
    private String content;
    private String category;
    private String status;
    private LocalDateTime createdAt;
    private Long authorId;
    private String authorName;
}
