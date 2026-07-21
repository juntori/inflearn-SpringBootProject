package com.example.crud.comment.service;

import com.example.crud.comment.dto.CommentCreateRequest;
import com.example.crud.comment.dto.CommentCreateResponse;
import com.example.crud.comment.dto.CommentGetResponse;
import com.example.crud.comment.entity.Comment;
import com.example.crud.comment.repository.CommentRepository;
import com.example.crud.global.exception.ScheduleNotFoundException;
import com.example.crud.schedule.entity.Schedule;
import com.example.crud.schedule.repository.ScheduleRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final ScheduleRepository scheduleRepository;

    @Transactional
    public CommentCreateResponse create(Long scheduleId, CommentCreateRequest request) {
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow(
                () -> new ScheduleNotFoundException("없는 일정입니다")
        );
        Comment comment = new Comment(request.getComment(), schedule.getUser(), schedule);
        return new CommentCreateResponse(
                comment.getId(),
                comment.getComment(),
                comment.getUser().getId(),
                comment.getSchedule().getId(),
                comment.getCreatedAt(),
                comment.getModifiedAt()
        );
    }

    @Transactional(readOnly = true)
    public List<CommentGetResponse> getAll(Long scheduleId) {
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow(
                () -> new ScheduleNotFoundException("없는 일정입니다")
        );
        List<Comment> comments = commentRepository.findAll();
        return comments.stream().map(
                comment -> new CommentGetResponse(
                        comment.getId(),
                        comment.getComment(),
                        comment.getUser().getId(),
                        comment.getSchedule().getId(),
                        comment.getCreatedAt(),
                        comment.getModifiedAt()
                )
        ).toList();
    }
}
