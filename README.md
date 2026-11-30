# Spring Boot 4 + JSP/JSTL + SQL Server - Đăng ký / Đăng nhập / Đăng xuất

Yêu cầu: JDK 17, Maven 3.9+, SQL Server (Express/Developer), VS Code.

## Chuẩn bị SQL Server
1. Bật **SQL Server and Windows Authentication mode** và đặt mật khẩu cho tài khoản `sa` (bật Login `sa`).
2. Mở *SQL Server Configuration Manager* -> SQL Server Network Configuration -> Protocols -> bật **TCP/IP**, cổng **1433**, rồi restart dịch vụ SQL Server.
3. Chạy `db/create_database.sql` trong SSMS để tạo database `shop_db`.
4. Sửa `spring.datasource.password` trong `src/main/resources/application.properties`.

## Chạy trong VS Code
1. Cài extension: *Extension Pack for Java* và *Spring Boot Extension Pack* (VS Code sẽ gợi ý sẵn).
2. Mở thư mục dự án (File > Open Folder), chờ VS Code nạp Maven.
3. Mở `DemoApplication.java` bấm **Run**, hoặc chạy lệnh `mvn spring-boot:run`.
4. Truy cập http://localhost:8090

Tài khoản admin tạo sẵn: `admin` / `admin123`.

## Chức năng
- `/register`: đăng ký (validate, kiểm tra trùng username/email, mã hóa BCrypt)
- `/login`: đăng nhập bằng username hoặc email (lưu session)
- `/logout`: đăng xuất (hủy session)

## Cấu trúc JSP (src/main/resources)
```
META-INF/
  commons/taglib.jsp
  WEB-INF/
    decorators/ admin.jsp, login.jsp, web.jsp
    views/
      admin/home.jsp
      web/ home.jsp, login.jsp, register.jsp
```
## Khu vực admin (chỉ role ADMIN)
- `/admin/categories`: CRUD danh mục, tìm kiếm theo tên/mô tả, phân trang (5 bản ghi/trang)
- `/admin/users`: CRUD người dùng, tìm kiếm theo tên đăng nhập/họ tên/email, phân trang
- Khi chạy lần đầu, hệ thống tự tạo 12 danh mục mẫu và 7 người dùng mẫu (`user01`..`user07` / `123456`) để xem phân trang.
