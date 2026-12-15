# Student Management

REST API quản lý sinh viên viết bằng Spring Boot 3 và Java 21+. Dữ liệu mẫu và dữ liệu tạo mới được lưu trong bộ nhớ, vì vậy sẽ được làm mới khi khởi động lại ứng dụng.

## Chạy ứng dụng

Đảm bảo đã cài JDK 21+ (project có Maven Wrapper nên không cần cài Maven riêng). Có thể chạy tại thư mục project bằng:

```powershell
powershell.exe -NoProfile -ExecutionPolicy Bypass -File .\run.ps1
```

Trong VS Code, mở đúng thư mục `student-management`, sau đó chọn **Terminal → Run Task → Run Student Management** để chạy hoặc nhấn **F5** với cấu hình **Debug Student Management** để debug.

Ứng dụng chạy tại `http://localhost:8081`.

## API

| Method | Đường dẫn | Chức năng |
|---|---|---|
| GET | `/api/students` | Lấy danh sách sinh viên |
| GET | `/api/students?keyword=an` | Tìm theo mã, tên, email hoặc ngành |
| GET | `/api/students/{id}` | Xem chi tiết |
| POST | `/api/students` | Thêm sinh viên |
| PUT | `/api/students/{id}` | Cập nhật sinh viên |
| DELETE | `/api/students/{id}` | Xóa sinh viên |

Ví dụ JSON gửi lên khi thêm hoặc cập nhật:

```json
{
  "studentCode": "SV003",
  "fullName": "Lê Minh Cường",
  "email": "cuong@example.com",
  "major": "Công nghệ thông tin",
  "gpa": 3.2
}
```

GPA phải nằm trong khoảng 0–4; mã sinh viên, họ tên, email và ngành học là bắt buộc.
