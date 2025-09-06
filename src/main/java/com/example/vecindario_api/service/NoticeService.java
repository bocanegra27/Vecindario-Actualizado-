package com.example.vecindario_api.service;

import com.example.vecindario_api.dto.CreateNoticeDto;
import com.example.vecindario_api.dto.NoticeDto;
import com.example.vecindario_api.entity.Notice;
import com.example.vecindario_api.entity.User;
import com.example.vecindario_api.exception.ResourceNotFoundException;
import com.example.vecindario_api.exception.UnauthorizedOperationException;
import com.example.vecindario_api.mapper.NoticeMapper;
import com.example.vecindario_api.repository.NoticeRepository;
import com.example.vecindario_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NoticeService {

    private final NoticeRepository noticeRepository;
    private final UserRepository userRepository;
    private final NoticeMapper noticeMapper;

    public NoticeDto createNotice(CreateNoticeDto createDto, String userEmail) {
        User author = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con email: " + userEmail));

        Notice notice = noticeMapper.toEntity(createDto);
        notice.setAuthor(author);
        notice.setCommunity(author.getCommunity()); // El aviso pertenece a la comunidad del autor.

        Notice savedNotice = noticeRepository.save(notice);
        return noticeMapper.toDto(savedNotice);
    }

    public List<NoticeDto> getNoticesForUserCommunity(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con email: " + userEmail));

        List<Notice> notices = noticeRepository.findByCommunityId(user.getCommunity().getId());
        return notices.stream()
                .map(noticeMapper::toDto)
                .collect(Collectors.toList());
    }

    public NoticeDto updateNotice(Long noticeId, CreateNoticeDto updateDto, String userEmail) {
        Notice notice = noticeRepository.findById(noticeId)
                .orElseThrow(() -> new ResourceNotFoundException("Aviso no encontrado con id: " + noticeId));

        // Verificación de autorización: ¿Es el usuario el autor del aviso?
        if (!notice.getAuthor().getEmail().equals(userEmail)) {
            throw new UnauthorizedOperationException("No tienes permiso para editar este aviso.");
        }

        notice.setTitle(updateDto.getTitle());
        notice.setContent(updateDto.getContent());
        notice.setCategory(updateDto.getCategory());
        notice.setStatus(updateDto.getStatus());

        Notice updatedNotice = noticeRepository.save(notice);
        return noticeMapper.toDto(updatedNotice);
    }

    public void deleteNotice(Long noticeId, String userEmail) {
        Notice notice = noticeRepository.findById(noticeId)
                .orElseThrow(() -> new ResourceNotFoundException("Aviso no encontrado con id: " + noticeId));

        // Verificación de autorización
        if (!notice.getAuthor().getEmail().equals(userEmail)) {
            throw new UnauthorizedOperationException("No tienes permiso para eliminar este aviso.");
        }

        noticeRepository.delete(notice);
    }
}
