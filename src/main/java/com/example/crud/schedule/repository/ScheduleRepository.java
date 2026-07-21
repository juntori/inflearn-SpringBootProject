package com.example.crud.schedule.repository;

import com.example.crud.schedule.entity.Schedule;
import com.example.crud.user.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    Page<Schedule> findAllByUser(User user, Pageable pageable);
}
