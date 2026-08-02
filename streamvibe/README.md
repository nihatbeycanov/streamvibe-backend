# StreamVibe Backend API

Backend API for the **StreamVibe** streaming platform, built with Java 21, Spring Boot 3, Spring Data JPA, Spring Security (JWT), MySQL, and Springdoc OpenAPI (Swagger).

Bu, **StreamVibe** streaming platforması üçün backend API-dir. Java 21, Spring Boot 3, Spring Data JPA, Spring Security (JWT), MySQL və Springdoc OpenAPI (Swagger) ilə qurulub.

---

## 1. Tech Stack / Texnologiyalar

- Java 21
- Spring Boot 3.3.4
- Gradle (Groovy DSL)
- Spring Data JPA + MySQL
- Spring Security + JJWT 0.12.6
- Springdoc OpenAPI (Swagger UI) 2.6.0
- Lombok

## 2. Prerequisites / Tələb olunanlar

- JDK 21 quraşdırılmış olmalıdır (`java -version` ilə yoxlaya bilərsiniz)
- MySQL server işə düşmüş olmalıdır, `streamvibe_db` bazası və 19 cədvəl **artıq mövcud olmalıdır** (bu layihə DDL yaratmır, `ddl-auto: validate` istifadə olunur)
- Gradle quraşdırılmış olmalıdır, ya da IntelliJ IDEA layihəni açanda özü idarə edəcək

## 3. Environment Variables / Mühit dəyişənləri

Aşağıdakı dəyişənləri sisteminizdə təyin edə bilərsiniz (təyin etməsəniz, default dəyərlər işləyəcək):

| Variable    | Default          | Açıqlama                    |
|-------------|------------------|------------------------------|
| DB_HOST     | localhost        | MySQL host                   |
| DB_PORT     | 3306             | MySQL port                   |
| DB_NAME     | streamvibe_db    | Verilənlər bazası adı        |
| DB_USER     | root             | MySQL istifadəçi adı         |
| DB_PASSWORD | root             | MySQL şifrə                  |

Git Bash-də dəyişən təyin etmək üçün (müvəqqəti, yalnız cari terminal sessiyası üçün):

```bash
export DB_USER=root
export DB_PASSWORD=parolunuz
```

## 4. Quraşdırma və İşə Salma / Setup & Run

Git Bash-də layihə qovluğuna keçib aşağıdakı addımları izləyin:

```bash
# 1. Layihə qovluğuna keçin
cd streamvibe

# 2. Gradle wrapper yoxdursa, sistem gradle ilə build edin
gradle build

# 3. Tətbiqi işə salın
gradle bootRun
```

Əgər IntelliJ IDEA istifadə edirsinizsə, sadəcə `build.gradle` faylını açıb "Open as Project" seçin — IDE avtomatik olaraq bütün dependency-ləri yükləyəcək və Gradle wrapper-i özü qura biləcək.

Tətbiq default olaraq **http://localhost:8080** ünvanında işə düşür.

## 5. Swagger UI

API-ni test etmək üçün:

```
http://localhost:8080/swagger-ui/index.html
```

Protected (JWT tələb edən) endpoint-ləri test etmək üçün sağ yuxarıda **Authorize** düyməsinə klikləyib, `/api/auth/login` ilə aldığınız `accessToken`-i belə daxil edin:

```
Bearer <sizin_access_token>
```

## 6. Layihə Strukturu / Project Structure

```
com.streamvibe
├── config        → Swagger/OpenAPI konfiqurasiyası
├── security       → JWT provider, filter, SecurityConfig, UserDetails
├── controller     → REST controller-lər
├── service        → Service interfeys + implementasiya
├── repository     → Spring Data JPA repository-lər
├── entity         → Mövcud MySQL cədvəllərinə uyğun JPA entity-lər
├── dto            → Request/Response DTO-lar + ApiResponse<T>
└── exception      → Global exception handler + custom exception-lar
```

## 7. Qeydlər / Notes

- `passwordHash` heç bir response DTO-da göstərilmir.
- Access token 15 dəqiqə, refresh token 7 gün etibarlıdır (refresh token DB-də saxlanılan random string-dir, JWT deyil).
- Bütün MySQL cədvəlləri **artıq mövcud olmalıdır** — bu layihə heç bir DDL yaratmır (`ddl-auto: validate`).
- Bütün controller-lər `ApiResponse<T>` formatında cavab qaytarır: `{ success, message, data }`.
