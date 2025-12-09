package com.example.document_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;

@Configuration
@EnableWebSecurity // Đảm bảo Spring Security được kích hoạt
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                // 1. Vô hiệu hóa CSRF (Cần thiết cho REST APIs, đặc biệt là POST/PUT)
                .csrf(AbstractHttpConfigurer::disable)

                // 2. Vô hiệu hóa CORS (Tùy chọn, tùy thuộc vào Frontend của bạn)
                // Bạn có thể bỏ qua nếu Frontend và Backend chạy cùng một origin.
                // .cors(AbstractHttpConfigurer::disable)

                // 3. Cấu hình ủy quyền (Authorization)
                .authorizeHttpRequests(authorize -> authorize
                        // Cho phép TẤT CẢ các request đi qua (Allow All)
                        .anyRequest().permitAll()
                );

        // Trả về SecurityFilterChain đã cấu hình
        return http.build();
    }
}