package com.minishop;

import com.minishop.dto.CheckoutForm;
import com.minishop.entity.Order;
import com.minishop.entity.OrderStatus;
import com.minishop.entity.Product;
import com.minishop.service.OrderService;
import com.minishop.service.ProductService;
import com.minishop.dto.CartItemDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MiniShopApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProductService productService;

    @Autowired
    private OrderService orderService;

    @Test
    void homePageLoadsForGuest() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk());
    }

    @Test
    void adminProductApiRejectsUnauthorizedWith403() throws Exception {
        mockMvc.perform(get("/api/admin/products"))
                .andExpect(status().isForbidden());
    }

    @Test
    void adminProductApiRejectsStaffWith403() throws Exception {
        mockMvc.perform(post("/api/admin/products")
                        .with(httpBasic("staff", "staff123")))
                .andExpect(status().isForbidden());
    }

    @Test
    void seededProductsAndOrderRulesWork() {
        List<Product> products = productService.findAll();
        assertThat(products).isNotEmpty();

        // RULE-003: Sản phẩm đầu tiên (ORD00001) không được phép xóa cứng
        Product usedProduct = products.stream()
                .filter(p -> productService.isProductUsedInOrders(p.getId()))
                .findFirst()
                .orElseThrow();
        assertThatThrownBy(() -> productService.deleteProduct(usedProduct.getId()))
                .isInstanceOf(IllegalStateException.class);

        // RULE-004: Tạo đơn COD mới và kiểm tra chuyển trạng thái một chiều
        Product p = products.get(0);
        CheckoutForm form = new CheckoutForm();
        form.setCustomerName("Nguyễn Văn Test");
        form.setPhone("0911222333");
        form.setAddress("Hà Nội");

        Order created = orderService.createCodOrder(form,
                List.of(new CartItemDto(p.getId(), p.getName(), p.getPrice(), p.getImageUrl(), 1)));
        assertThat(created.getStatus()).isEqualTo(OrderStatus.Pending);
        assertThat(created.isCancellable()).isTrue();

        // Không được nhảy cóc Pending -> Done
        assertThatThrownBy(() -> orderService.updateOrderStatus(created.getId(), OrderStatus.Done))
                .isInstanceOf(IllegalStateException.class);

        // Khách hủy đơn trong 2 giờ -> Cancelled
        Order cancelled = orderService.cancelOrderByCustomer(created.getId());
        assertThat(cancelled.getStatus()).isEqualTo(OrderStatus.Cancelled);
    }
}
