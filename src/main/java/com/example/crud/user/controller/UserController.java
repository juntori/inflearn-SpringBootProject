package com.example.crud.user.controller;

import com.example.crud.user.dto.*;
import com.example.crud.user.service.UserService;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/users")
    public ResponseEntity<UserCreateResponse> create(
            @Valid @RequestBody UserCreateRequest request
    ) {
        return ResponseEntity.ok(userService.create(request));
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserGetResponse>> getAll(){
        return ResponseEntity.ok(userService.getAll());
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<UserGetResponse> getOne(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getOne(userId));
    }

    @PutMapping("/users/{userId}")
    public ResponseEntity<UserUpdateResponse> update(
            @PathVariable Long userId,
            @Valid @RequestBody UserUpdateRequest request
    ) {
        return ResponseEntity.ok(userService.update(userId, request));
    }

    @DeleteMapping("/users/{userId}")
    public void delete(@PathVariable Long userId){
        userService.delete(userId);
    }
}
