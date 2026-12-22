package com.minishop.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class ProductForm {

    private Long id;

    @NotBlank(message = "Tên sản phẩm không được để trống.")
    @Size(max = 150, message = "Tên sản phẩm tối đa 150 ký tự.")
    private String name;

    @NotNull(message = "Vui lòng nhập giá bán.")
    @DecimalMin(value = "1000", message = "Giá bán phải lớn hơn 0 (tối thiểu 1.000đ).")
    private BigDecimal price;

    @NotBlank(message = "Vui lòng nhập đường dẫn hình ảnh (.jpg, .png, .webp, .svg).")
    @Size(max = 500, message = "Đường dẫn ảnh tối đa 500 ký tự.")
    @Pattern(
        regexp = "^(https?://|/images/).+\\.(jpg|jpeg|png|webp|svg)$",
        flags = Pattern.Flag.CASE_INSENSITIVE,
        message = "Đường dẫn ảnh phải bắt đầu bằng http://, https:// hoặc /images/ và có đuôi .jpg, .png, .webp hoặc .svg."
    )
    private String imageUrl;

    @Size(max = 2000, message = "Mô tả tối đa 2000 ký tự.")
    private String description;

    public ProductForm() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
