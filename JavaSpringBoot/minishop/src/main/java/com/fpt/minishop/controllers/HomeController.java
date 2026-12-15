package com.fpt.minishop.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    // Truy cập trang chủ: http://localhost:8080/
    @GetMapping("/")
    public String home() {
        return "Chao mung den voi cua hang sach Minishop!";
    }
}