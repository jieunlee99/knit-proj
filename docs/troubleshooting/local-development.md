# 로컬 개발 문제 해결

## H2 Console이 404를 반환함

### 증상

`/h2-console` 접속 시 `No static resource h2-console` 또는 404 응답이 발생한다.

### 원인

Spring Boot 4에서는 H2 웹 콘솔 지원 모듈이 별도 의존성으로 분리되어 있다.

### 해결

`build.gradle`에 다음 의존성이 있어야 한다.

```gradle
runtimeOnly 'com.h2database:h2'
runtimeOnly 'org.springframework.boot:spring-boot-h2console'
```

`application.properties`에서 콘솔을 활성화한다.

```properties
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

## 8080 포트가 이미 사용 중임

### 증상

```text
Web server failed to start. Port 8080 was already in use.
```

### 원인

이전 Spring Boot 프로세스가 실행 중이거나 IntelliJ에서 애플리케이션을 중복 실행했다.

### 해결

- 기존 실행을 종료하고 애플리케이션을 한 번만 실행한다.
- 필요한 경우 `application.properties`에서 임시 포트를 설정한다.

```properties
server.port=8081
```

## IntelliJ가 JPA 테이블 또는 컬럼을 찾지 못함

### 증상

```text
Cannot resolve table 'yarn_products'
Cannot resolve column 'length_per_100g'
```

### 원인

현재 스키마는 H2 인메모리 DB에 Hibernate가 실행 시 생성한다. IntelliJ의 정적 DB 검사는 실행 중 생성되는 스키마를 알지 못할 수 있다.

### 해결

애플리케이션과 테스트가 정상이고 H2 Console에서 테이블을 조회할 수 있다면 실행 오류가 아니다. 배포 DB와 마이그레이션 도구를 도입할 때 IDE 데이터 소스를 연결한다.

## Mockito 동적 에이전트 경고

### 증상

```text
Mockito is currently self-attaching to enable the inline-mock-maker.
Dynamic loading of agents will be disallowed by default in a future release.
```

### 원인

Mockito가 inline mock maker 사용을 위해 Byte Buddy 에이전트를 동적으로 로드한다.

### 현재 처리

현재 Java 21 테스트 실패는 아니므로 기능 개발을 계속한다. JDK 또는 Mockito 업그레이드 전에 공식 Mockito 권장 방식으로 테스트 JVM의 Java agent 설정을 추가한다.

