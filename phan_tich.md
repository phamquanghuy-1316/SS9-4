# Phân Tích Cấu Hình Logging Dev vs Prod

## 1. Sự Khác Biệt Mục Đích Cấu Hình

### Môi Trường Dev (Development)
**Mục tiêu:**
- Hỗ trợ nhà phát triển debugging ứng dụng
- Hiển thị thông tin chi tiết để dễ theo dõi và phát hiện lỗi
- Tốc độ phát triển và kiểm tra là ưu tiên

**Đặc điểm:**
- **Output:** Console (màn hình terminal)
- **Log Level:** DEBUG
- **Lợi ích:** 
  - Lập trình viên có thể xem logs trực tiếp, real-time
  - Không chiếm dung lượng ổ cứng
  - Dễ dàng theo dõi flow chương trình

### Môi Trường Prod (Production)
**Mục tiêu:**
- Ghi nhận những sự kiện quan trọng trong hệ thống
- Bảo vệ tài nguyên server (ổ cứng, bộ nhớ)
- Duy trì hiệu suất và ổn định của hệ thống

**Đặc điểm:**
- **Output:** File (app.log)
- **Log Level:** INFO (chỉ ghi những logs quan trọng)
- **Tự động Rotate:** Cắt file khi vượt 10MB
- **Lưu trữ:** Giữ tối đa 30 ngày
- **Lợi ích:**
  - Không làm đầy ổ cứng server (tự động xóa logs cũ)
  - Có được lịch sử hệ thống để audit/troubleshooting
  - Giảm I/O trên console, tăng hiệu suất

## 2. Bảng So Sánh Chi Tiết

| Tiêu Chí | Dev | Prod |
|---------|-----|------|
| Đầu ra (Output) | Console/Stdout | File (app.log) |
| Log Level | DEBUG | INFO |
| Tự động Rotate | Không | Có (10MB/file) |
| Thời gian Lưu | Không giới hạn | 30 ngày |
| Dung lượng | Không giới hạn | 10MB/file |
| Mục đích | Debugging phát triển | Monitoring + Lưu trữ |

## 3. Lợi Ích Của Cấu Hình RollingFileAppender

- **SizeBasedTriggeringPolicy (10MB):** 
  - Cắt file tự động khi đạt 10MB
  - Tránh file log bị quá lớn
  
- **TimeBasedRollingPolicy (30 ngày):**
  - Tự động xóa logs cũ hơn 30 ngày
  - Giải phóng dung lượng ổ cứng tự động
  - Tiết kiệm chi phí lưu trữ

## 4. Cấu Hình SLF4J + Logback (Spring Boot)

Spring Boot mặc định sử dụng **Logback** thông qua SLF4J. File cấu hình chính:
- **logback-spring.xml:** Tệp cấu hình Logback cho Spring Boot
- Hỗ trợ `<springProfile>` để phân biệt cấu hình theo profile

