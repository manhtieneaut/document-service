package com.example.document_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    private boolean success;
    private int status; // Mã HTTP Status Code (ví dụ: 200, 400, 500)
    private String message; // Thông báo chi tiết cho người dùng/developer

    // 2. Dữ liệu trả về (Payload)
    private T data;
}
