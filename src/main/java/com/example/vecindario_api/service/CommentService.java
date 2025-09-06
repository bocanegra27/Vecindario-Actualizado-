package com.example.vecindario_api.service;

import com.example.vecindario_api.dto.CommentDto;
import com.example.vecindario_api.dto.CreateCommentDto;
import com.example.vecindario_api.entity.Comment;
import com.example.vecindario_api.entity.Notice;
import com.example.vecindario_api.entity.User;
import com.example.vecindario_api.exception.ResourceNotFoundException;
import com.example.vecindario_api.exception.UnauthorizedOperationException;
import com.example.vecindario_api.mapper.CommentMapper;
import com.example.vecindario_api.repository.CommentRepository;
import com.example.vecindario_api.repository.NoticeRepository;
import com.example.vecindario_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final NoticeRepository noticeRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;

    public CommentDto createComment(Long noticeId, CreateCommentDto createDto, String userEmail) {
        User author = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con email: " + userEmail));

        Notice notice = noticeRepository.findById(noticeId)
                .orElseThrow(() -> new ResourceNotFoundException("Aviso no encontrado con id: " + noticeId));

        if (!Objects.equals(author.getCommunity().getId(), notice.getCommunity().getId())) {
            throw new UnauthorizedOperationException("No puedes comentar en un aviso de otra comunidad.");
        }

        Comment comment = Comment.builder()
                .content(createDto.getContent())
                .author(author)
                .notice(notice)
                .build();

        Comment savedComment = commentRepository.save(comment);
        return commentMapper.toDto(savedComment);
    }

    public List<CommentDto> getCommentsForNotice(Long noticeId, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con email: " + userEmail));

        Notice notice = noticeRepository.findById(noticeId)
                .orElseThrow(() -> new ResourceNotFoundException("Aviso no encontrado con id: " + noticeId));

        // Verificación de autorización
        if (!Objects.equals(user.getCommunity().getId(), notice.getCommunity().getId())) {
            throw new UnauthorizedOperationException("No puedes ver comentarios de un aviso de otra comunidad.");
        }

        List<Comment> comments = commentRepository.findByNoticeId(noticeId);
        return comments.stream()
                .map(commentMapper::toDto)
                .collect(Collectors.toList());
    }

    public void deleteComment(Long commentId, String userEmail) {
        User currentUser = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con email: " + userEmail));

        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comentario no encontrado con id: " + commentId));

        boolean isCommentAuthor = comment.getAuthor().getId().equals(currentUser.getId());
        boolean isNoticeAuthor = comment.getNotice().getAuthor().getId().equals(currentUser.getId());

        if (!isCommentAuthor && !isNoticeAuthor) {
            throw new UnauthorizedOperationException("No tienes permiso para eliminar este comentario.");
        }

        commentRepository.delete(comment);
    }
}
