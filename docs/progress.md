# 개발 진행 상황

마지막 업데이트: 2026-12-17

## 현재 상태

- 현재 브랜치: `feature/yarn-stock`
- 기준 브랜치: `main`
- 진행 중인 목표: 로트별 실 재고 기능 구현
- 다음 구현 목표: 실 재고 등록 기능

## 완료한 작업

### 프로젝트 기반

- Spring Boot 4.1, Java 21, Gradle 프로젝트 구성
- H2 인메모리 데이터베이스 및 H2 Console 구성
- PostgreSQL 드라이버 추가
- 패키지명을 `com.knitproj`로 정리
- Git 커밋 규칙과 PR 템플릿 구성
- 프로젝트 목표와 MVP 범위를 `README.md`에 기록

### 실 상품 등록

- `YarnProduct` 엔티티 구현
  - 제조사
  - 상품명
  - 성분
  - 100g당 길이
- 길이 값에 `BigDecimal` 사용
- 100g당 길이가 0 이하인 상품의 생성 방지
- `YarnProductRepository` 구현
- `YarnProductCreateCommand`와 등록 서비스 구현
- HTTP 요청 DTO와 응답 DTO 분리
- `POST /api/yarn-products` 구현
- 등록 성공 시 `201 Created`, `Location` 헤더와 상품 정보 반환

### 실 상품 조회

- `GET /api/yarn-products` 목록 조회 구현
- 목록을 ID 오름차순으로 반환
- 등록된 상품이 없으면 빈 배열 반환
- `GET /api/yarn-products/{id}` 단건 조회 구현
- 미존재 상품에 `YarnProductNotFoundException` 사용
- `GlobalExceptionHandler`에서 미존재 상품을 `404 Not Found`로 변환
- 오류 코드와 메시지를 포함하는 `ApiErrorResponse` 구현

### 실 상품 수정·삭제

- `PUT /api/yarn-products/{id}` 전체 필드 수정 구현
- 수정 요청에 Bean Validation 적용
- 엔티티 변경 메서드와 JPA 변경 감지 사용
- `DELETE /api/yarn-products/{id}` 삭제 구현
- 수정·삭제 대상이 없으면 기존 `404 Not Found` 오류 응답 재사용
- 삭제 성공 시 `204 No Content` 반환

### 실 재고 도메인

- `YarnStock` 엔티티 구현
  - 실 상품 참조
  - 색상
  - 로트 번호
  - 구매일
  - 현재 보유 중량
- 실 상품과 재고를 다대일 연관관계로 매핑
- 보유 중량에 `BigDecimal` 사용
- 음수 보유 중량으로 재고를 생성하지 못하도록 제한
- 보유 길이를 저장하지 않고 상품의 100g당 길이와 보유 중량으로 계산
- `YarnStockRepository` 구현
- 영속성 컨텍스트 초기화 후 실 상품과 로트별 재고의 JPA 연관관계 조회 검증

### 테스트

- `YarnProduct` 도메인 테스트
- `YarnProductRepository` JPA 저장·조회 테스트
- `YarnProductService` 등록 테스트
- `YarnProductService` 목록·단건·미존재 상품 조회 테스트
- `YarnProductController` 목록·단건·404 응답 통합 테스트
- `YarnProduct` 수정과 유효하지 않은 길이 테스트
- `YarnProductService` 수정·삭제 테스트
- `YarnProductController` 수정·삭제·검증·404 응답 통합 테스트
- `YarnStock` 생성·보유 길이 계산·유효하지 않은 재고 테스트
- `YarnStockRepository` JPA 저장·조회 테스트
- Spring 애플리케이션 컨텍스트 테스트
- 2026-12-17 `./gradlew test` 전체 26개 테스트 통과

## 주요 설계 결정

- 상품 공통 정보와 실제 로트별 재고를 별도 엔티티로 관리한다.
- 보유 길이는 DB에 저장하지 않고 보유 무게와 100g당 길이로 계산한다.
- API 요청 객체, 애플리케이션 명령 객체, 엔티티를 분리한다.
- 로컬 개발은 H2를 사용하고 배포 전 PostgreSQL로 전환한다.
- 이미지 기반 게이지 측정은 MVP 완료 후 진행한다.
- 뜨개 기법별 YouTube 강의 링크와 메모를 저장하는 기능을 프로젝트 요구사항에 포함한다. 프로젝트별 연결 방식과 독립적인 기법 라이브러리 방식 중 어떤 모델을 사용할지는 구현 전에 결정한다.

자세한 내용은 `docs/adr/0001-separate-yarn-product-and-stock.md`를 참고한다.

## 현재 작업: 실 재고 도메인

완료 조건:

- [x] 재고가 하나의 실 상품을 참조한다.
- [x] 색상과 로트 번호를 재고별로 관리한다.
- [x] 구매일과 현재 보유 중량을 저장한다.
- [x] 음수 보유 중량을 허용하지 않는다.
- [x] 보유 길이를 저장하지 않고 계산한다.
- [x] 도메인 테스트가 통과한다.
- [x] 전체 테스트가 통과한다.

## 아직 해결되지 않은 항목

- 등록 API의 HTTP 계층 테스트가 아직 없다.
- 실 재고의 Repository와 CRUD API가 아직 없다.
- Bean Validation 오류의 공통 응답 형식이 없다.
- Spring Security 의존성은 임시로 비활성화되어 있다.
- H2 인메모리 DB를 사용하므로 애플리케이션 종료 시 데이터가 초기화된다.
- Mockito 동적 에이전트 로딩 경고가 발생한다. 현재 테스트 실패는 아니며 추후 빌드 설정에서 정리한다.

## 다음 작업

1. 실 재고 등록 요청 DTO와 서비스 구현
2. `POST /api/yarn-stocks` 구현
3. 실 재고 목록·단건 조회 API 구현
4. 실 재고 수정·삭제 API 구현

## 작업 이력

### 2026-12-17

- 저장소의 실제 구현 상태를 기준으로 지속 가능한 프로젝트 문서 구조를 정리했다.
- `AGENTS.md`에 프로젝트 목표, 도메인 규칙, 구현·테스트·Git 지침을 작성했다.
- 설계 결정과 로컬 개발 문제를 별도 문서로 분리했다.
- 다음 구현 목표를 실 상품 조회 API로 확정했다.
- 기존 대화 기록에서 기법별 YouTube 참고 링크 저장 요구사항을 확인해 프로젝트 문서에 반영했다.
- 프로젝트와 무관한 개인 취업 정보는 공개 저장소 문서에 포함하지 않았다.
- 실 상품 목록·단건 조회 API를 구현했다.
- 미존재 상품에 대한 공통 404 JSON 응답을 구현했다.
- 서비스 및 MockMvc 통합 테스트를 추가하고 전체 12개 테스트 통과를 확인했다.
- 실 상품 전체 필드 수정 API와 삭제 API를 구현했다.
- 수정 요청 검증과 수정·삭제 대상의 404 응답 테스트를 추가했다.
- 전체 21개 테스트 통과를 확인했다.
- 실 상품과 로트별 재고를 분리한 `YarnStock` 엔티티를 구현했다.
- 보유 중량을 기반으로 현재 보유 길이를 계산하는 도메인 규칙을 추가했다.
- 음수 보유 중량과 실 상품 누락을 방지하는 테스트를 추가했다.
- 전체 25개 테스트 통과를 확인했다.
- `YarnStockRepository`와 JPA 저장·조회 테스트를 추가했다.
- 영속성 컨텍스트를 초기화한 뒤 실 상품 연관관계와 재고 정보가 복원되는지 검증했다.
- 전체 26개 테스트 통과를 확인했다.
