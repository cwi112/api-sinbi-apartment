# 신비아파트 API

아파트 입주민 앱 [app-sinbi-apartment](https://github.com/cwi112/app-sinbi-apartment)의 서버 API입니다.

## 주요 기능

- 로그인과 권한 구분(관리자 · 입주민)
- 아파트 소식, 민원, 모임 게시글과 댓글
- 방문 차량 신청과 승인, 우리 집 차량
- 관리비, 입주민 · 세대원

## 사용 기술

Java 17, Spring Boot, Spring Security, JWT, JPA, PostgreSQL, Swagger

## 실행

```bash
cp .env.example .env    # DB 정보와 비밀 값을 채웁니다
./gradlew bootRun
```
