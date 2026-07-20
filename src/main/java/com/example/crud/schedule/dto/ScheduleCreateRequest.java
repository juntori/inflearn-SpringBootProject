package com.example.crud.schedule.dto;

import lombok.Getter;

@Getter
public class ScheduleCreateRequest {
    private String name;
    private String title;
    private String content;
}
