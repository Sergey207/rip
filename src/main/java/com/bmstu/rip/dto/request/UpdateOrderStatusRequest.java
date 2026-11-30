package com.bmstu.rip.dto.request;

import jakarta.validation.constraints.NotBlank;

public class UpdateOrderStatusRequest {
    @NotBlank(message = "Статус обязателен")
    private String status;

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}