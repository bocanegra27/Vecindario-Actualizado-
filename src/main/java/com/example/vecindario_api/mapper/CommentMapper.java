package com.example.vecindario_api.mapper;

import com.example.vecindario_api.dto.CommentDto;
import com.example.vecindario_api.entity.Comment;
import org.springframework.stereotype.Component;

@Component
public class CommentMapper {

    public CommentDto toDto(Comment comment) {
        if (comment == null) {
            return null;
        }

        CommentDto dto = new CommentDto();
        dto.setId(comment.getId());
        dto.setContent(comment.getContent());
        dto.setCreatedAt(comment.getCreatedAt());

        if (comment.getAuthor() != null) {
            dto.setAuthorId(comment.getAuthor().getId());
            dto.setAuthorName(comment.getAuthor().getName());
        }

        if (comment.getNotice() != null) {
            dto.setNoticeId(comment.getNotice().getId());
        }

        return dto;
    }
}
