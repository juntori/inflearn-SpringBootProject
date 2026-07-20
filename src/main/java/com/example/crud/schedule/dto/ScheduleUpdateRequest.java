package com.example.crud.schedule.dto;

import lombok.Getter;

@Getter
public class ScheduleUpdateRequest {
    private String name;
    private String title;
    private String content;
}
