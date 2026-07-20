package com.example.crud.user.service;

import com.example.crud.global.exception.DuplicateEmailException;
import com.example.crud.global.exception.UserNotFoundException;
import com.example.crud.user.dto.*;
import com.example.crud.user.entity.User;
import com.example.crud.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public UserCreateResponse create(UserCreateRequest request) {
        if (userRepository.existsByEmail(request.getEmail())){
            throw new DuplicateEmailException("이미 사용중인 이메일입니다.");
        }
        User user = new User(request.getName(), request.getEmail(),request.getPassword());
        userRepository.save(user);
        return new UserCreateResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getCreatedAt(),
                user.getModifiedAt()
        );
    }

    public List<UserGetResponse> getAll() {
        List<User> users = userRepository.findAll();
        return users.stream().map(
                user -> new UserGetResponse(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getCreatedAt(),
                        user.getModifiedAt()
                )
        ).toList();
    }

    public UserGetResponse getOne(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new UserNotFoundException("존재하지 않는 회원입니다.")
        );
        return new UserGetResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getCreatedAt(),
                user.getModifiedAt()
        );
    }

    public UserUpdateResponse update(Long userId, UserUpdateRequest request) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new UserNotFoundException("존재하지 않는 회원입니다.")
        );

        user.update(request.getName(), request.getEmail(), request.getPassword());
        return new UserUpdateResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getCreatedAt(),
                user.getModifiedAt()
        );
    }

    public void delete(Long userId) {
        boolean existence = userRepository.existsById(userId);
        if (!existence){
            throw new UserNotFoundException("존재하지 않는 회원입니다.");
        }
        userRepository.deleteById(userId);
    }
}