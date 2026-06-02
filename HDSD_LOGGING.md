# Hướng Dẫn Cấu Hình Logging Spring Boot

## 📋 Tệp Được Tạo

### 1. `phan_tich.md` 
- Phân tích chi tiết sự khác biệt giữa Dev và Prod
- Bảng so sánh các tiêu chí

### 2. `logback-spring.xml` (tại: `src/main/resources/logback-spring.xml`)
- Cấu hình Logback chính để xử lý logging
- Hỗ trợ 2 profile: `dev` và `prod`

### 3. `application-dev.properties` & `application-prod.properties`
- Cấu hình profile riêng cho Dev và Prod

---

## 🚀 Cách Chạy Ứng Dụng

### Chế Độ Dev (Console Logging - DEBUG)

#### 1. Dùng Gradle
```bash
./gradlew bootRun --args='--spring.profiles.active=dev'
```

#### 2. Dùng Maven (nếu có pom.xml)
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"
```

#### 3. Chạy JAR trực tiếp
```bash
java -jar app.jar --spring.profiles.active=dev
```

### Chế Độ Prod (File Logging - INFO)

#### 1. Dùng Gradle
```bash
./gradlew bootRun --args='--spring.profiles.active=prod'
```

#### 2. Dùng Maven
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=prod"
```

#### 3. Chạy JAR trực tiếp
```bash
java -jar app.jar --spring.profiles.active=prod
```

---

## 📂 Cấu Trúc Thư Mục Sau Khi Chạy Prod

```
project-root/
├── logs/
│   ├── app.log                    # File log hiện tại
│   ├── app.2026-06-02.0.log.zip   # File log cũ (được nén)
│   ├── app.2026-06-02.1.log.zip
│   └── ... (tối đa 30 file hoặc 30 ngày)
├── src/
├── build/
└── ...
```

---

## 📊 Chi Tiết Cấu Hình RollingFileAppender

### Kích thước tối đa một file:
```xml
<maxFileSize>10MB</maxFileSize>
```
- Khi file `app.log` vượt 10MB → tự động lưu thành `app.2026-06-02.0.log.zip` (nén)
- Tạo file `app.log` mới để tiếp tục ghi logs

### Thời gian lưu trữ:
```xml
<maxHistory>30</maxHistory>
```
- Giữ logs trong 30 ngày
- Logs cũ hơn 30 ngày sẽ bị xóa tự động

### Naming Pattern:
```xml
<fileNamePattern>logs/app.%d{yyyy-MM-dd}.%i.log.zip</fileNamePattern>
```
- `%d{yyyy-MM-dd}` = ngày (2026-06-02)
- `%i` = số thứ tự file (0, 1, 2, ...)
- `.zip` = tự động nén lại

---

## 🔧 Log Level Giải Thích

| Level | Dev | Prod | Mô tả |
|-------|-----|------|-------|
| DEBUG | ✅ | ❌ | Thông tin chi tiết cho debugging |
| INFO | ✅ | ✅ | Thông tin chung (ứng dụng bắt đầu, kết nối DB, etc.) |
| WARN | ✅ | ✅ | Cảnh báo (deprecated API, resource leak, etc.) |
| ERROR | ✅ | ✅ | Lỗi (exception, failed request, etc.) |

---

## ✅ Kiểm Tra Cấu Hình

### 1. Chạy Dev Profile
```bash
./gradlew clean bootRun --args='--spring.profiles.active=dev'
```
**Kết quả mong đợi:**
- Logs hiển thị trên console
- Log level: DEBUG
- Không có thư mục `logs/`

### 2. Chạy Prod Profile
```bash
./gradlew clean bootRun --args='--spring.profiles.active=prod'
```
**Kết quả mong đợi:**
- Thư mục `logs/` được tạo
- File `logs/app.log` được tạo
- Logs **không** hiển thị trên console
- Log level: INFO

---

## 📝 Lưu Ý Quan Trọng

1. **Thư mục `logs/` phải writable:** 
   - Trên Linux/Mac: `chmod 755 logs/`
   - Trên Windows: Đảm bảo user có quyền write

2. **Không mất logs khi tắt app:**
   - Logback tự động flush buffer khi shutdown
   - Logs sẽ được ghi đầy đủ

3. **Performance:**
   - File appender có buffer (async) trong production
   - Console appender tốt hơn cho development (real-time)

4. **Backup/Lưu trữ Long-term:**
   - Có thể copy các file `.zip` để lưu archive
   - Hoặc setup ELK Stack/Splunk cho centralized logging

---

## 🎯 Tuyên Bố Yêu Cầu Đã Hoàn Thành

✅ **Dev:** In ra Console, mức DEBUG
✅ **Prod:** Lưu ra file app.log, cắt file khi vượt 10MB, giữ tối đa 30 ngày, mức INFO
✅ **File phân tích:** phan_tich.md
✅ **File cấu hình:** logback-spring.xml với `<springProfile>`

