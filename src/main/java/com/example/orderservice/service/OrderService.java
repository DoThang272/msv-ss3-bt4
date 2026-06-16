package com.example.orderservice.service;

import com.example.orderservice.dto.OrderRequestDTO;
import com.example.orderservice.dto.OrderResponseDTO;
import com.example.orderservice.entity.Order;
import com.example.orderservice.exception.ResourceNotFoundException;
import com.example.orderservice.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public OrderResponseDTO createOrder(OrderRequestDTO request) {
        // Kiểm tra nghiệp vụ: số lượng bắt buộc phải lớn hơn 0
        if (request.getQuantity() == null || request.getQuantity() <= 0) {
            throw new IllegalArgumentException("Số lượng sản phẩm đặt hàng phải lớn hơn 0!");
        }

        // Giả lập lấy giá sản phẩm từ Product Service (Ví dụ: giá cố định là 200,000đ)
        // Trong thực tế, bước này bạn sẽ dùng RestTemplate/FeignClient để gọi GET /api/v1/products/{id}
        double mockProductPrice = 200000.0;
        double totalAmount = mockProductPrice * request.getQuantity();

        Order order = new Order();
        order.setCustomerId(request.getCustomerId());
        order.setProductId(request.getProductId());
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(totalAmount);

        try {
            Order savedOrder = orderRepository.save(order);
            return mapToResponse(savedOrder);
        } catch (Exception e) {
            // Nếu có lỗi phát sinh từ DB (mất kết nối, sai cấu trúc bảng...), ném ra để GlobalExceptionHandler xử lý lỗi 500
            throw new RuntimeException("Không thể lưu đơn hàng vào Cơ sở dữ liệu.");
        }
    }

    public OrderResponseDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Đơn hàng với ID " + id + " không tồn tại!"));
        return mapToResponse(order);
    }

    private OrderResponseDTO mapToResponse(Order order) {
        return new OrderResponseDTO(
                order.getId(),
                order.getCustomerId(),
                order.getProductId(),
                order.getOrderDate(),
                order.getTotalAmount()
        );
    }
}