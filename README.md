# Sinh E-Commerce

Website bán hàng đơn giản xây dựng bằng Spring Boot và Thymeleaf.

## Công Nghệ Sử Dụng

- **Backend**: Spring Boot 3.2.1
- **Frontend**: Thymeleaf, HTML, CSS
- **Database**: MySQL
- **Build Tool**: Maven
- **Java Version**: 17

## Tính Năng

- Xem danh sách sản phẩm
- Tìm kiếm sản phẩm
- Lọc sản phẩm theo danh mục
- Xem chi tiết sản phẩm
- Thêm sản phẩm vào giỏ hàng
- Quản lý giỏ hàng (cập nhật số lượng, xóa sản phẩm)
- Đặt hàng với thông tin giao hàng
- Thanh toán giả lập (COD, Chuyển khoản)
- Xác nhận đơn hàng

## Yêu Cầu Hệ Thống

- JDK 17 trở lên
- Maven 3.6+
- MySQL 8.0+

## Cài Đặt và Chạy

### 1. Cài đặt MySQL

Đảm bảo MySQL đã được cài đặt và đang chạy trên máy.

### 2. Cấu hình Database

Mở file `src/main/resources/application.properties` và cập nhật thông tin kết nối MySQL:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

Thay `YOUR_PASSWORD` bằng mật khẩu MySQL của bạn.

### 3. Build và Run

```bash
# Build project
mvn clean install

# Run application
mvn spring-boot:run
```

Hoặc chạy trực tiếp từ IDE (IntelliJ IDEA, Eclipse, VS Code):
- Import project as Maven project
- Run class `EcommerceApplication.java`

### 4. Truy cập ứng dụng

Mở trình duyệt và truy cập: `http://localhost:8080`

## Cấu Trúc Dự Án

```
Sinh_project/
├── src/
│   ├── main/
│   │   ├── java/com/ecommerce/
│   │   │   ├── controller/          # Controllers xử lý request
│   │   │   ├── model/               # Entity classes
│   │   │   ├── repository/          # JPA Repositories
│   │   │   ├── service/             # Business logic
│   │   │   └── EcommerceApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/             # CSS files
│   │       │   ├── js/              # JavaScript files
│   │       │   └── images/          # Images
│   │       ├── templates/           # Thymeleaf templates
│   │       │   ├── fragments/       # Reusable fragments
│   │       │   ├── index.html
│   │       │   ├── product-detail.html
│   │       │   ├── cart.html
│   │       │   ├── checkout.html
│   │       │   └── order-confirmation.html
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## Database Schema

Ứng dụng sẽ tự động tạo các bảng sau trong MySQL:

- `categories` - Danh mục sản phẩm
- `products` - Sản phẩm
- `users` - Người dùng
- `orders` - Đơn hàng
- `order_items` - Chi tiết đơn hàng

## Thêm Dữ Liệu Mẫu

Sau khi chạy ứng dụng lần đầu, bạn có thể thêm dữ liệu mẫu trực tiếp vào MySQL:

```sql
-- Thêm danh mục
INSERT INTO categories (name, description) VALUES 
('Điện thoại', 'Điện thoại thông minh các loại'),
('Laptop', 'Máy tính xách tay'),
('Phụ kiện', 'Phụ kiện điện tử');

-- Thêm sản phẩm
INSERT INTO products (name, description, price, stock_quantity, image_url, category_id, active) VALUES 
('iPhone 15 Pro', 'Điện thoại iPhone mới nhất', 29990000, 50, 'https://via.placeholder.com/300', 1, true),
('Samsung Galaxy S24', 'Flagship Android mới nhất', 24990000, 40, 'https://via.placeholder.com/300', 1, true),
('MacBook Pro M3', 'Laptop cao cấp cho dân design', 45990000, 20, 'https://via.placeholder.com/300', 2, true),
('Dell XPS 15', 'Laptop cho lập trình viên', 35990000, 30, 'https://via.placeholder.com/300', 2, true),
('AirPods Pro', 'Tai nghe không dây', 5990000, 100, 'https://via.placeholder.com/300', 3, true);
```

## Phát Triển Tiếp

Các tính năng có thể thêm:

- [ ] Trang quản trị admin (CRUD sản phẩm, quản lý đơn hàng)
- [ ] Đăng ký/Đăng nhập người dùng
- [ ] Xác thực JWT
- [ ] Upload ảnh sản phẩm
- [ ] Đánh giá và bình luận sản phẩm
- [ ] Lọc và sắp xếp sản phẩm nâng cao
- [ ] Tích hợp cổng thanh toán thực (VNPay, Momo)
- [ ] Email xác nhận đơn hàng
- [ ] Theo dõi trạng thái đơn hàng

## License

MIT License
