# UglyPhotos Backend

Spring Boot Java 기반의 단계형 콘텐츠 콘테스트 커뮤니티 백엔드입니다.

## 현재 구현 범위

- Clean Architecture + Hexagonal Architecture 방향의 패키지 분리
- 인메모리 저장소 기반 MVP API
- 회원가입, 로그인, 내 정보 조회
- 카테고리 생성/목록/상세 조회
- 그룹 생성, 초대코드 가입, 내 그룹 조회, 멤버 조회
- 그룹 게시물 업로드, 그룹/카테고리별 피드 조회
- 좋아요 생성/취소/수 조회
- 노출 게시물 상세 조회 시 조회수 증가
- 그룹/카테고리별 랭킹 조회
- 외부 JSON 계약 `snake_case` 적용

## 실행

```bash
./gradlew bootRun
```

## 테스트

```bash
./gradlew test --console=plain
```

## 빌드 검증

```bash
./gradlew compileJava test --console=plain
```

## API 계약

- 구현 API 계약은 프로젝트 루트의 `api.json`에 OpenAPI 3 형식으로 정리한다.
- 요청/응답 JSON 필드는 `snake_case`를 사용한다.

## 구조

```text
src/main/java/com/uglyphotos
├── adapter
│   ├── in/web
│   │   ├── controller
│   │   ├── dto
│   │   │   ├── base
│   │   │   ├── request
│   │   │   └── response
│   │   ├── exception
│   │   └── security
│   └── out/persistence
├── application
│   └── {domain}
│       ├── dto
│       ├── port
│       ├── repository
│       └── service
├── config
├── domain
└── infrastructure
```

랭킹은 `like_count`를 우선 기준으로 사용하고, 동률이면 `view_count`를 기준으로 정렬한다.

현재 저장소는 빠른 MVP 검증을 위해 인메모리 저장소와 임시 bearer token을 사용한다. DB, JWT, 파일 저장소는 application port를 유지한 채 adapter 구현만 교체하는 방식으로 확장한다.
