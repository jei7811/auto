# Kedu Guestbook (Spring Boot)
간단한 방명록 예제입니다. **실행 가능한 JAR**로 빌드됩니다.

## 빠른 시작
```bash
# 1) 빌드 (Maven 필요)
mvn -DskipTests package

# 2) 실행
java -jar target/kedu-guestbook-0.1.0.jar

# 3) 브라우저
http://localhost:8080
```

- H2 파일 DB를 ./data/guestbook.* 로 사용합니다 (컨테이너/서버 재시작 후에도 데이터 유지).
- H2 콘솔: http://localhost:8080/h2  (JDBC URL: `jdbc:h2:file:./data/guestbook`)

## 주요 기술
- Spring Boot 3.x (web, thymeleaf, data-jpa, validation)
- H2 Database (file mode)
- JPA/Hibernate 자동 스키마 생성 (`spring.jpa.hibernate.ddl-auto=update`)

## 패키지 구조
- `com.kedu.guestbook.KeduGuestbookApplication` : 메인 클래스
- `com.kedu.guestbook.controller.GuestbookController` : 컨트롤러
- `com.kedu.guestbook.model.Entry` : 엔티티
- `com.kedu.guestbook.repo.EntryRepository` : JPA 리포지토리
- `src/main/resources/templates/index.html` : Thymeleaf 템플릿
