package com.minishop.service;

import com.minishop.dto.ProductForm;
import com.minishop.entity.Product;
import com.minishop.repository.OrderItemRepository;
import com.minishop.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;

    public ProductService(ProductRepository productRepository, OrderItemRepository orderItemRepository) {
        this.productRepository = productRepository;
        this.orderItemRepository = orderItemRepository;
    }

    /**
     * FR-001: Xem và tìm kiếm danh sách sản phẩm.
     */
    public List<Product> searchProducts(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return productRepository.findAllByOrderByCreatedAtDesc();
        }
        return productRepository.findByNameContainingIgnoreCaseOrderByCreatedAtDesc(keyword.trim());
    }

    public List<Product> findAll() {
        return productRepository.findAllByOrderByCreatedAtDesc();
    }

    /**
     * FR-002: Xem chi tiết sản phẩm.
     */
    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    public boolean isProductUsedInOrders(Long productId) {
        return orderItemRepository.existsByProductId(productId);
    }

    @Transactional
    public Product createProduct(ProductForm form) {
        String trimmedName = form.getName().trim();
        if (productRepository.existsByNameIgnoreCase(trimmedName)) {
            throw new IllegalArgumentException("Tên sản phẩm \"" + trimmedName + "\" đã tồn tại trong hệ thống.");
        }
        Product product = new Product(
                trimmedName,
                form.getPrice(),
                form.getImageUrl().trim(),
                form.getDescription() != null ? form.getDescription().trim() : ""
        );
        return productRepository.save(product);
    }

    @Transactional
    public Product updateProduct(Long id, ProductForm form) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy sản phẩm cần cập nhật."));
        String trimmedName = form.getName().trim();
        if (productRepository.existsByNameIgnoreCaseAndIdNot(trimmedName, id)) {
            throw new IllegalArgumentException("Tên sản phẩm \"" + trimmedName + "\" đã được dùng cho sản phẩm khác.");
        }
        product.setName(trimmedName);
        product.setPrice(form.getPrice());
        product.setImageUrl(form.getImageUrl().trim());
        product.setDescription(form.getDescription() != null ? form.getDescription().trim() : "");
        return productRepository.save(product);
    }

    /**
     * RULE-003: Không cho phép xóa cứng sản phẩm nếu mã sản phẩm đã tồn tại trong bảng ORDER_ITEM.
     */
    @Transactional
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new IllegalArgumentException("Không tìm thấy sản phẩm cần xóa.");
        }
        if (orderItemRepository.existsByProductId(id)) {
            throw new IllegalStateException("Không thể xóa sản phẩm này vì đã từng xuất hiện trong đơn hàng (RULE-003).");
        }
        productRepository.deleteById(id);
    }

    public long countAll() {
        return productRepository.count();
    }
}
