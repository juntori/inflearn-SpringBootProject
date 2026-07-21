# Spring Boot 일정 관리 API

회원이 일정을 등록하고, 일정에 댓글을 작성할 수 있는 Spring Boot 기반 REST API 프로젝트입니다.

- 인프런 Spring Boot 부트캠프 개인 프로젝트
- 주요 기능: 회원 관리, 일정 관리, 댓글 관리, 입력값 검증, 비밀번호 암호화, 예외 처리, 페이지네이션

---

## 1. 프로젝트 소개

이 프로젝트는 다음과 같은 도메인으로 구성되어 있습니다.

- **회원(User)**: 회원가입 및 회원 정보 관리
- **일정(Schedule)**: 회원별 일정 등록 및 관리
- **댓글(Comment)**: 일정에 댓글 등록 및 조회

회원 한 명은 여러 개의 일정을 작성할 수 있으며, 하나의 일정에는 여러 개의 댓글이 작성될 수 있습니다.

---

## 2. 기술 스택

Language : Java 21
Framework : Spring Boot

---

## 3. 주요 기능
### User
- 회원 등록
- 전체 회원 조회
- 단일 회원 조회
- 회원 정보 수정
- 회원 삭제

### Schedule
- 회원별 일정 등록
- 회원별 일정 목록 조회
- 일정 단건 조회
- 일정 수정
- 일정 삭제

### Comment
- 일정에 댓글 등록
- 일정 댓글 목록 조회

## 4. API 명세
### 회원 API

| 기능 | Method | URL | 성공 코드 |
|---|---|---|---|
| 회원 등록 | POST | `/users` | 200 OK |
| 전체 회원 조회 | GET | `/users` | 200 OK |
| 단일 회원 조회 | GET | `/users/{userId}` | 200 OK |
| 회원 수정 | PUT | `/users/{userId}` | 200 OK |
| 회원 삭제 | DELETE | `/users/{userId}` | 200 OK |

### 일정 API

| 기능 | Method | URL | 성공 코드 |
|---|---|---|---|
| 일정 등록 | POST | `/users/{userId}/schedules` | 200 OK |
| 일정 목록 조회 | GET | `/users/{userId}/schedules` | 200 OK |
| 일정 단건 조회 | GET | `/users/{userId}/schedules/{scheduleId}` | 200 OK |
| 일정 수정 | PUT | `/users/{userId}/schedules/{scheduleId}` | 200 OK |
| 일정 삭제 | DELETE | `/users/{userId}/schedules/{scheduleId}` | 200 OK |

### 댓글 API

| 기능 | Method | URL | 성공 코드 |
|---|---|---|---|
| 댓글 등록 | POST | `/schedules/{scheduleId}/comment` | 200 OK |
| 댓글 목록 조회 | GET | `/schedules/{scheduleId}/comment` | 200 OK |

## 5. ERD
![스크린샷 2026-07-21 오후 2.55.39.png](../../../../var/folders/tz/y3kcq96d1h94k40l_cn9qzw00000gn/T/TemporaryItems/NSIRD_screencaptureui_TaaIm6/%EC%8A%A4%ED%81%AC%EB%A6%B0%EC%83%B7%202026-07-21%20%EC%98%A4%ED%9B%84%202.55.39.png)

