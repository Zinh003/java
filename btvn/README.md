# MiniShop — Website Bán Điện Thoại Trực Tuyến (COD)

Dự án được xây dựng bằng **Java Spring Boot 3.4.5**, **Thymeleaf (HTML5)**, **CSS3 Responsive**, **JavaScript**, và **H2 Database** (tự động tạo bảng & dữ liệu mẫu khi khởi động), bám sát tài liệu **SRS v1.0.1 (`miniShopProject`)**.

---

## 1. Tính năng đã triển khai

### Khách hàng (Không cần đăng nhập)
- **SCR-001 (`/` — Trang chủ & Tìm kiếm)**: Hiển thị lưới sản phẩm điện thoại, tìm kiếm theo từ khóa (`FR-001`). Báo `"Không tìm thấy sản phẩm"` khi không có kết quả khớp.
- **SCR-002 (`/products/{id}` — Chi tiết sản phẩm)**: Hiển thị hình ảnh, giá bán, mô tả, sản phẩm gợi ý và nút thêm vào giỏ (`FR-002`). Báo lỗi và quay về trang chủ nếu sản phẩm không tồn tại.
- **SCR-003 (`/cart` — Giỏ hàng)**: Lưu theo phiên (`HttpSession`), hỗ trợ tăng/giảm số lượng (`1..99`), xóa món và tự động tính lại tổng tiền (`FR-003`, `FR-004`, `RULE-002`).
- **SCR-004 (`/checkout` — Thanh toán COD)**: Miễn phí vận chuyển **0đ**, kiểm tra bắt buộc họ tên, SĐT (`0xxxxxxxxx`, 10–11 số), địa chỉ. Sinh mã đơn hàng duy nhất (`ORD00001`...), xóa giỏ hàng và hiển thị trang xác nhận (`FR-007`).
- **Tra cứu & Hủy đơn (`/orders/track`)**: Tra cứu theo mã đơn hàng hoặc SĐT (`FR-005`). Cho phép hủy đơn khi ở trạng thái `Pending` trong vòng **2 giờ (120 phút)** kể từ lúc đặt (GMT+7); quá hạn nút hủy tự động ẩn và bị chặn phía server (`FR-008`, `RULE-001`).

### Quản trị nội bộ (Đăng nhập tại `/admin/login`)
- **Tổng quan doanh thu (`/admin/dashboard`)**: Theo dõi doanh thu các đơn `Done` hướng tới mục tiêu `OBJ-001` (100 triệu VNĐ/tháng).
- **Quản lý đơn hàng (`/admin/orders`)**: Lọc theo trạng thái và cập nhật tiến trình một chiều `Pending → Shipping → Done` (`RULE-004`). Dành cho **Owner** và **Staff**.
- **Quản lý sản phẩm (`/admin/products`)**: Chỉ dành cho **Owner** (`ROLE_OWNER`). Chặn xóa cứng đối với sản phẩm đã từng xuất hiện trong `ORDER_ITEM` (`RULE-003`).
- **Bảo mật REST API (`NFR-002`)**: Các endpoint `/api/admin/products/**` và `/api/admin/orders/**` trả về **HTTP 403 Forbidden** nếu không đủ quyền.

---

## 2. Tài khoản mẫu & Dữ liệu H2

| Vai trò | Tên đăng nhập | Mật khẩu | Quyền hạn |
|---|---|---|---|
| **Chủ cửa hàng (Owner)** | `owner` | `owner123` | CRUD sản phẩm, xem doanh thu, cập nhật trạng thái đơn |
| **Nhân viên BH (Staff)** | `staff` | `staff123` | Xem & cập nhật trạng thái đơn (`Pending → Shipping → Done`) |

- **H2 Database**: Tự động lưu file tại `./data/minishopdb.mv.db` và tự tạo bảng + dữ liệu mẫu khi chạy lần đầu.
- **H2 Console**: `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:file:./data/minishopdb`
  - Username: `sa` | Password: *(để trống)*
- **Đơn hàng mẫu**:
  - `ORD00001` — Trạng thái `Done` (đã tính vào doanh thu)
  - `ORD00002` — Trạng thái `Shipping`
  - `ORD00003` — Trạng thái `Pending` (đặt cách đây 25 phút để thử nghiệm hủy đơn <= 2 giờ)

---

## 3. Cách chạy dự án

Yêu cầu: **Java 21+** và **Maven** (hoặc mở trực tiếp thư mục dự án bằng **IntelliJ IDEA / Eclipse / VS Code** — các IDE sẽ tự nhận file `pom.xml`).

```bash
# Chạy bằng Maven
mvn spring-boot:run

# Hoặc build file jar rồi chạy
mvn clean package
java -jar target/minishop-1.0.0.jar
```

Sau khi khởi động, truy cập:
- Trang khách hàng: `http://localhost:8080`
- Trang quản trị: `http://localhost:8080/admin/login`
- Kiểm thử bảo mật API (trả về HTTP 403 khi không xác thực):
  - `GET http://localhost:8080/api/admin/products`
  - `POST http://localhost:8080/api/admin/products` (dùng Basic Auth `staff:staff123` cũng trả về HTTP 403)
