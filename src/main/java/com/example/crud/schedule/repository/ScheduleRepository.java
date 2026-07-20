package com.example.crud.schedule.repository;

import com.example.crud.schedule.entity.Schedule;
import com.example.crud.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    List<Schedule> findAllByUser(User user);
}
