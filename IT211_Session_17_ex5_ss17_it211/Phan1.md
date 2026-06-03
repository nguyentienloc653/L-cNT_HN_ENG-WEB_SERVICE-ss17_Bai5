# PHẦN 1 - PHÂN TÍCH THIẾT KẾ BẢO MẬT GAME ARCADE

## 1. Phân quyền theo URL trong SecurityConfig

Phân quyền theo URL giúp chặn truy cập ngay từ Security Filter Chain trước khi request đi vào Controller.

Ví dụ:

* /admin/** chỉ ADMIN.
* /moderator/** chỉ MODERATOR hoặc ADMIN.
* /games/** yêu cầu người dùng đăng nhập.

Ưu điểm:

* Hiệu năng tốt.
* Bảo vệ ở tầng đầu tiên.
* Dễ quản lý các nhóm API lớn.

Nhược điểm:

* Không kiểm tra được dữ liệu nghiệp vụ.
* Không xử lý được các điều kiện phụ thuộc tham số đầu vào.

---

## 2. Phân quyền cấp phương thức

@PreAuthorize và @Secured được sử dụng trực tiếp tại Controller hoặc Service.

### @Secured

Phù hợp khi:

* Chỉ kiểm tra role.
* Điều kiện đơn giản.

Ví dụ:

```java id="lxb7l8"
@Secured("ROLE_ADMIN")
```

### @PreAuthorize

Phù hợp khi:

* Kiểm tra nhiều role.
* Sử dụng SpEL.
* Phụ thuộc dữ liệu đầu vào.
* Gọi service để kiểm tra nghiệp vụ.

Ví dụ:

```java id="j4m1qk"
@PreAuthorize(
    "hasRole('ADMIN') or " +
    "@gameSecurityService.isOwner(#gameId, authentication.name)"
)
```

---

## 3. Giải pháp đề xuất

Kết hợp cả hai cơ chế:

### SecurityConfig

Dùng để:

* Chặn toàn bộ nhóm URL.
* Kiểm soát quyền tổng quát.

### @PreAuthorize và @Secured

Dùng để:

* Kiểm tra chi tiết.
* Xử lý logic nghiệp vụ.
* Kiểm soát tài nguyên cụ thể.

Cách tiếp cận nhiều lớp này giúp tăng tính bảo mật, giảm rủi ro cấu hình sai và dễ mở rộng khi hệ thống phát triển.
    