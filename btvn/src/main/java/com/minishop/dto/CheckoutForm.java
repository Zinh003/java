package com.minishop.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CheckoutForm {

    @NotBlank(message = "Vui lòng nhập họ và tên người nhận.")
    @Size(max = 100, message = "Họ tên không được vượt quá 100 ký tự.")
    private String customerName;

    @NotBlank(message = "Vui lòng nhập số điện thoại nhận hàng.")
    @Pattern(regexp = "^0\\d{9,10}$", message = "Số điện thoại phải bắt đầu bằng số 0 và gồm 10–11 chữ số.")
    private String phone;

    @NotBlank(message = "Vui lòng nhập địa chỉ giao hàng chi tiết.")
    @Size(max = 255, message = "Địa chỉ không được vượt quá 255 ký tự.")
    private String address;

    public CheckoutForm() {
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
