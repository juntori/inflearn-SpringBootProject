package com.example.crud.schedule.controller;

import com.example.crud.schedule.dto.*;
import com.example.crud.schedule.service.ScheduleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ScheduleController {
    private final ScheduleService scheduleService;

    @PostMapping("/users/{userId}/schedules")
    public ResponseEntity<ScheduleCreateResponse> create(
            @PathVariable Long userId,
            @Valid @RequestBody ScheduleCreateRequest request
    ) {
        return ResponseEntity.ok(scheduleService.create(userId, request));
    }

    @GetMapping("/users/{userId}/schedules")
    public ResponseEntity<Page<ScheduleGetResponse>> getAll(
            @PathVariable Long userId,
            @PageableDefault(size = 10, sort = "createdAt",direction = Sort.Direction.DESC) Pageable pageable
    ){
        return ResponseEntity.ok(scheduleService.getAll(userId, pageable));
    }

    @GetMapping("/users/{userId}/schedules/{scheduleId}")
    public ResponseEntity<ScheduleGetResponse> getOne(
            @PathVariable Long scheduleId
    ) {
        return ResponseEntity.ok(scheduleService.getOne(scheduleId));
    }

    @PutMapping("/users/{userId}/schedules/{scheduleId}")
    public ResponseEntity<ScheduleUpdateResponse> update(
            @PathVariable Long scheduleId,
            @Valid @RequestBody ScheduleUpdateRequest request
    ) {
        return ResponseEntity.ok(scheduleService.update(scheduleId, request));
    }

    @DeleteMapping("/users/{userId}/schedules/{scheduleId}")
    public void delete(@PathVariable Long scheduleId){
        scheduleService.delete(scheduleId);
    }
}
