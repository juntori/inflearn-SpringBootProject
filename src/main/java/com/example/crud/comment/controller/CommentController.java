package com.example.crud.comment.controller;

import com.example.crud.comment.dto.CommentCreateRequest;
import com.example.crud.comment.dto.CommentCreateResponse;
import com.example.crud.comment.dto.CommentGetResponse;
import com.example.crud.comment.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @PostMapping("/schedules/{scheduleId}/comment")
    public ResponseEntity<CommentCreateResponse> create(
            @PathVariable Long scheduleId,
            @RequestBody CommentCreateRequest request
    ) {
        return ResponseEntity.ok(commentService.create(scheduleId, request));
    }

    @GetMapping("/schedules/{scheduleId}/comment")
    public ResponseEntity<List<CommentGetResponse>> getAll(
            @PathVariable Long scheduleId
    ) {
        return ResponseEntity.ok(commentService.getAll(scheduleId));
    }
}
