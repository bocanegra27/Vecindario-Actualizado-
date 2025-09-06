package com.example.vecindario_api.controller;

import com.example.vecindario_api.dto.CommentDto;
import com.example.vecindario_api.dto.CreateCommentDto;
import com.example.vecindario_api.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api") // Base path para todos los endpoints de comentarios
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    // Crear un comentario para un aviso específico
    @PostMapping("/notices/{noticeId}/comments")
    public ResponseEntity<CommentDto> createComment(@PathVariable Long noticeId,
                                                    @Valid @RequestBody CreateCommentDto createDto,
                                                    Authentication authentication) {
        String userEmail = authentication.getName();
        CommentDto createdComment = commentService.createComment(noticeId, createDto, userEmail);
        return new ResponseEntity<>(createdComment, HttpStatus.CREATED);
    }

    // Obtener todos los comentarios de un aviso específico
    @GetMapping("/notices/{noticeId}/comments")
    public ResponseEntity<List<CommentDto>> getCommentsForNotice(@PathVariable Long noticeId,
                                                                 Authentication authentication) {
        String userEmail = authentication.getName();
        List<CommentDto> comments = commentService.getCommentsForNotice(noticeId, userEmail);
        return ResponseEntity.ok(comments);
    }

    // Eliminar un comentario por su ID
    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long commentId,
                                              Authentication authentication) {
        String userEmail = authentication.getName();
        commentService.deleteComment(commentId, userEmail);
        return ResponseEntity.noContent().build();
    }
}
