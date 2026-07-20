package com.example.crud.user.service;

import com.example.crud.global.config.PasswordEncoder;
import com.example.crud.global.exception.DuplicateEmailException;
import com.example.crud.global.exception.UserNotFoundException;
import com.example.crud.user.dto.*;
import com.example.crud.user.entity.User;
import com.example.crud.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserCreateResponse create(UserCreateRequest request) {
        if (userRepository.existsByEmail(request.getEmail())){
            throw new DuplicateEmailException("이미 사용중인 이메일입니다.");
        }

        //비밀번호 암호화
        String encodedPassword =
                passwordEncoder.encode(request.getPassword());

        User user = new User(request.getName(), request.getEmail(),encodedPassword);
        userRepository.save(user);
        return new UserCreateResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getCreatedAt(),
                user.getModifiedAt()
        );
    }

    @Transactional(readOnly = true)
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

    @Transactional(readOnly = true)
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

    @Transactional
    public UserUpdateResponse update(Long userId, UserUpdateRequest request) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new UserNotFoundException("존재하지 않는 회원입니다.")
        );

        //비밀번호 암호화
        String encodedPassword =
                passwordEncoder.encode(request.getPassword());

        user.update(request.getName(), request.getEmail(), encodedPassword);
        return new UserUpdateResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getCreatedAt(),
                user.getModifiedAt()
        );
    }

    @Transactional
    public void delete(Long userId) {
        boolean existence = userRepository.existsById(userId);
        if (!existence){
            throw new UserNotFoundException("존재하지 않는 회원입니다.");
        }
        userRepository.deleteById(userId);
    }
}