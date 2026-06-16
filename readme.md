Trong kiến trúc Monolith (Đơn khối), tất cả các bảng (customers, products, orders) đều nằm chung một database. Do đó, bạn có thể dễ dàng dùng @ManyToOne và @JoinColumn để tạo khóa ngoại vật lý (Foreign Key) giúp bảo toàn tính toàn vẹn dữ liệu.

Tuy nhiên, trong hệ thống Microservices:

    Chia tách vật lý: customer_db, product_db, và order_db là 3 database hoàn toàn độc lập (thậm chí có thể nằm trên các server khác nhau).

    Mất liên kết trực tiếp: Một hệ quản trị cơ sở dữ liệu (như PostgreSQL) không thể tạo ràng buộc khóa ngoại (Foreign Key Constraint) xuyên qua một database khác trên một ứng dụng chạy ở port khác.

    Đảm bảo tính tự chủ (Loose Coupling): Nếu Order Service gắn chặt với bảng của Product Service qua DB, khi Product Service thay đổi cấu trúc bảng, Order Service sẽ bị lỗi (phá vỡ tính độc lập).

    Giải pháp: Chúng ta chỉ lưu các trường định danh dạng số (customerId, productId) dưới dạng các cột bình thường. Khi cần lấy thông tin chi tiết (như tên khách hàng hay tên sản phẩm), Order Service sẽ gọi API (qua RestTemplate hoặc OpenFeign) sang các service tương ứng để truy vấn.