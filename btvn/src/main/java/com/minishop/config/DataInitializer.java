package com.minishop.config;

import com.minishop.entity.*;
import com.minishop.repository.OrderRepository;
import com.minishop.repository.ProductRepository;
import com.minishop.repository.UserAccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserAccountRepository userAccountRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserAccountRepository userAccountRepository,
                           ProductRepository productRepository,
                           OrderRepository orderRepository,
                           PasswordEncoder passwordEncoder) {
        this.userAccountRepository = userAccountRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        seedUsers();
        seedProductsAndOrders();
    }

    private void seedUsers() {
        if (userAccountRepository.findByUsername("owner").isEmpty()) {
            userAccountRepository.save(new UserAccount(
                    "owner",
                    passwordEncoder.encode("owner123"),
                    "ROLE_OWNER",
                    "Nguyễn Văn Hùng (Chủ cửa hàng)"
            ));
        }
        if (userAccountRepository.findByUsername("staff").isEmpty()) {
            userAccountRepository.save(new UserAccount(
                    "staff",
                    passwordEncoder.encode("staff123"),
                    "ROLE_STAFF",
                    "Trần Thị Mai (Nhân viên bán hàng)"
            ));
        }
    }

    private void seedProductsAndOrders() {
        if (productRepository.count() > 0) {
            return;
        }

        List<Product> products = productRepository.saveAll(List.of(
                new Product(
                        "iPhone 16 Pro Max 256GB",
                        BigDecimal.valueOf(34_990_000L),
                        "/images/iphone-16-pro-max.svg",
                        "Màn hình Super Retina XDR 6.9 inch, chip Apple A18 Pro mạnh mẽ, khung Titan tự nhiên, camera 48MP zoom quang 5x, pin dùng cả ngày dài."
                ),
                new Product(
                        "iPhone 15 128GB",
                        BigDecimal.valueOf(19_490_000L),
                        "/images/iphone-15.svg",
                        "Thiết kế Dynamic Island hiện đại, cổng USB-C tiện lợi, chip A16 Bionic mượt mà, camera chính 48MP sắc nét trong mọi điều kiện sáng."
                ),
                new Product(
                        "Samsung Galaxy S24 Ultra 5G",
                        BigDecimal.valueOf(28_990_000L),
                        "/images/galaxy-s24-ultra.svg",
                        "Khung viền Titan cao cấp, bút S Pen tích hợp, camera 200MP hỗ trợ Galaxy AI, màn hình AMOLED 6.8 inch 120Hz siêu sáng."
                ),
                new Product(
                        "Samsung Galaxy A55 5G 128GB",
                        BigDecimal.valueOf(9_690_000L),
                        "/images/galaxy-a55.svg",
                        "Viền kim loại cứng cáp, kháng nước bụi IP67, pin 5000mAh sạc nhanh 25W, màn hình Super AMOLED 120Hz rực rỡ."
                ),
                new Product(
                        "Xiaomi 14T Pro 512GB",
                        BigDecimal.valueOf(16_490_000L),
                        "/images/xiaomi-14t-pro.svg",
                        "Ống kính Leica thế hệ mới, chip Dimensity 9300+, sạc siêu nhanh 120W đầy pin chỉ trong 19 phút, bộ nhớ lớn 512GB."
                ),
                new Product(
                        "Xiaomi Redmi Note 13 Pro",
                        BigDecimal.valueOf(6_890_000L),
                        "/images/redmi-note-13-pro.svg",
                        "Camera 200MP OIS chụp đêm ấn tượng, màn hình AMOLED 1.5K viền siêu mỏng, sạc nhanh 67W phù hợp học tập và giải trí."
                ),
                new Product(
                        "OPPO Reno12 5G 256GB",
                        BigDecimal.valueOf(12_290_000L),
                        "/images/oppo-reno12.svg",
                        "Thiết kế mặt lưng gợn sóng 3D mỏng nhẹ, chân dung AI thông minh, kết nối 5G ổn định và viên pin 5000mAh bền bỉ."
                ),
                new Product(
                        "Vivo V30e 5G 256GB",
                        BigDecimal.valueOf(8_990_000L),
                        "/images/vivo-v30e.svg",
                        "Đèn vòng Aura chuyên chụp chân dung ban đêm, thiết kế siêu mỏng 7.65mm, pin lớn 5500mAh tối ưu cho nhu cầu hàng ngày."
                )
        ));

        if (orderRepository.count() == 0 && products.size() >= 4) {
            LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Ho_Chi_Minh"));

            // Đơn 1: Đã hoàn thành (tính vào doanh thu OBJ-001)
            Order ord1 = new Order(
                    "ORD00001",
                    "Nguyễn Minh Anh",
                    "0912345678",
                    "123 Đường Cầu Giấy, Quận Cầu Giấy, Hà Nội",
                    products.get(0).getPrice()
            );
            ord1.setStatus(OrderStatus.Done);
            ord1.setCreatedAt(now.minusDays(2));
            ord1.addItem(new OrderItem(products.get(0), 1, products.get(0).getPrice()));

            // Đơn 2: Đang giao hàng
            Order ord2 = new Order(
                    "ORD00002",
                    "Lê Hoàng Nam",
                    "0987654321",
                    "45 Lê Lợi, Quận 1, TP. Hồ Chí Minh",
                    products.get(2).getPrice()
            );
            ord2.setStatus(OrderStatus.Shipping);
            ord2.setCreatedAt(now.minusHours(5));
            ord2.addItem(new OrderItem(products.get(2), 1, products.get(2).getPrice()));

            // Đơn 3: Chờ xử lý (trong vòng 2h để demo tính năng hủy đơn FR-008)
            BigDecimal ord3Total = products.get(3).getPrice().multiply(BigDecimal.valueOf(2));
            Order ord3 = new Order(
                    "ORD00003",
                    "Phạm Thảo Vy",
                    "0901122334",
                    "88 Nguyễn Văn Linh, Quận Hải Châu, Đà Nẵng",
                    ord3Total
            );
            ord3.setStatus(OrderStatus.Pending);
            ord3.setCreatedAt(now.minusMinutes(25));
            ord3.addItem(new OrderItem(products.get(3), 2, products.get(3).getPrice()));

            orderRepository.saveAll(List.of(ord1, ord2, ord3));
        }
    }
}
