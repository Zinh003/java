package com.fpt.minishop.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fpt.minishop.entities.ProductEntity;

@RestController
public class ProductController {

    private List<ProductEntity> getSampleBooks() {
        List<ProductEntity> books = new ArrayList<>();
        books.add(new ProductEntity("Dac Nhan Tam", 85000));
        books.add(new ProductEntity("Nha Gia Kim", 79000));
        books.add(new ProductEntity("De Men Phieu Luu Ky", 50000));
        books.add(new ProductEntity("Tuoi Tre Dang Gia Bao Nhieu", 90000));
        return books;
    }

    // 1. Lấy danh sách tất cả sách: http://localhost:8080/products
    @GetMapping("/products")
    public List<ProductEntity> getAllBooks() {
        return getSampleBooks();
    }

    // 2. Lấy chi tiết 1 cuốn sách theo tên chính xác (@PathVariable):
    // Test: http://localhost:8080/products/Nha Gia Kim
    @GetMapping("/products/{name}")
    public ProductEntity getBookByName(@PathVariable String name) {
        for (ProductEntity book : getSampleBooks()) {
            if (book.getName().equalsIgnoreCase(name)) {
                return book;
            }
        }
        return null;
    }

    // 3. Tìm sách theo từ khóa tên (@RequestParam):
    // Test: http://localhost:8080/products/search?keyword=Gia
    @GetMapping("/products/search")
    public List<ProductEntity> searchBook(@RequestParam String keyword) {
        List<ProductEntity> result = new ArrayList<>();
        for (ProductEntity book : getSampleBooks()) {
            if (book.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(book);
            }
        }
        return result;
    }

    // 4. Lọc các cuốn sách có giá nhỏ hơn hoặc bằng mức giá chỉ định:
    // Test: http://localhost:8080/products/max-price?price=80000
    @GetMapping("/products/max-price")
    public List<ProductEntity> getBooksByMaxPrice(@RequestParam double price) {
        List<ProductEntity> result = new ArrayList<>();
        for (ProductEntity book : getSampleBooks()) {
            if (book.getPrice() <= price) {
                result.add(book);
            }
        }
        return result;
    }
}