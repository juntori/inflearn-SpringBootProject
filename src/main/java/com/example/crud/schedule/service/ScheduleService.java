package com.example.crud.schedule.service;

import com.example.crud.comment.repository.CommentRepository;
import com.example.crud.global.exception.ScheduleNotFoundException;
import com.example.crud.global.exception.UserNotFoundException;
import com.example.crud.schedule.dto.*;
import com.example.crud.schedule.entity.Schedule;
import com.example.crud.schedule.repository.ScheduleRepository;
import com.example.crud.user.entity.User;
import com.example.crud.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleService {
    private final ScheduleRepository scheduleRepository;
    private final UserRepository userRepository;
    private final CommentRepository commentRepository;

    @Transactional
    public ScheduleCreateResponse create(Long userId, ScheduleCreateRequest request) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new UserNotFoundException("존재하지 않는 회원입니다.")
        );
        Schedule schedule = new Schedule(request.getTitle(), request.getContent(), user);
        scheduleRepository.save(schedule);
        return new ScheduleCreateResponse(
                schedule.getId(),
                schedule.getTitle(),
                schedule.getContent(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()
        );
    }

    @Transactional(readOnly = true)
    public Page<ScheduleGetResponse> getAll(Long userId, Pageable pageable) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new UserNotFoundException("존재하지 않는 회원입니다.")
        );

        Page<Schedule> schedules = scheduleRepository.findAllByUser(user, pageable);
        return schedules.map(
                schedule -> new ScheduleGetResponse(
                        schedule.getId(),
                        schedule.getTitle(),
                        schedule.getContent(),
                        commentRepository.countByScheduleId(schedule.getId()),
                        schedule.getCreatedAt(),
                        schedule.getModifiedAt(),
                        schedule.getUser().getName()
                ));
    }

    @Transactional(readOnly = true)
    public ScheduleGetResponse getOne(Long scheduleId) {
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow(
                () -> new ScheduleNotFoundException("없는 일정입니다")
        );
        return new ScheduleGetResponse(
                schedule.getId(),
                schedule.getTitle(),
                schedule.getContent(),
                commentRepository.countByScheduleId(schedule.getId()),
                schedule.getCreatedAt(),
                schedule.getModifiedAt(),
                schedule.getUser().getName()
        );
    }

    @Transactional
    public ScheduleUpdateResponse update(Long scheduleId, ScheduleUpdateRequest request) {
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow(
                () -> new ScheduleNotFoundException("없는 일정입니다.")
        );
        schedule.update(request.getTitle(), request.getContent());
        return new ScheduleUpdateResponse(
                schedule.getId(),
                schedule.getTitle(),
                schedule.getContent(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()
        );
    }

    @Transactional
    public void delete(Long scheduleId) {
        boolean existence = scheduleRepository.existsById(scheduleId);
        if (!existence){
            throw new ScheduleNotFoundException("없는 일정입니다.");
        }
        scheduleRepository.deleteById(scheduleId);
    }
}
