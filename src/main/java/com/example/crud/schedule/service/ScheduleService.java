package com.example.crud.schedule.service;

import com.example.crud.schedule.dto.*;
import com.example.crud.schedule.entity.Schedule;
import com.example.crud.schedule.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleService {
    private final ScheduleRepository scheduleRepository;

    public ScheduleCreateResponse create(ScheduleCreateRequest request) {
        Schedule schedule = new Schedule(request.getName(), request.getTitle(), request.getContent());
        scheduleRepository.save(schedule);
        return new ScheduleCreateResponse(
                schedule.getId(),
                schedule.getName(),
                schedule.getTitle(),
                schedule.getContent(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()
        );
    }

    public List<ScheduleGetResponse> getAll() {
        List<Schedule> schedules = scheduleRepository.findAll();
        return schedules.stream().map(
                schedule -> new ScheduleGetResponse(
                        schedule.getId(),
                        schedule.getName(),
                        schedule.getTitle(),
                        schedule.getContent(),
                        schedule.getCreatedAt(),
                        schedule.getModifiedAt()
                )).toList();
    }

    public ScheduleGetResponse getOne(Long scheduleId) {
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow(
                () -> new IllegalArgumentException("없는 일정입니다")
        );
        return new ScheduleGetResponse(
                schedule.getId(),
                schedule.getName(),
                schedule.getTitle(),
                schedule.getContent(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()
        );
    }

    public ScheduleUpdateResponse update(Long scheduleId, ScheduleUpdateRequest request) {
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow(
                () -> new IllegalArgumentException("없는 일정입니다.")
        );
        schedule.update(request.getName(), request.getTitle(), request.getContent());
        return new ScheduleUpdateResponse(
                schedule.getId(),
                schedule.getName(),
                schedule.getTitle(),
                schedule.getContent(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()
        );
    }

    public void delete(Long scheduleId) {
        boolean existence = scheduleRepository.existsById(scheduleId);
        if (!existence){
            throw new IllegalArgumentException("없는 일정입니다.");
        }
        scheduleRepository.deleteById(scheduleId);
    }
}
