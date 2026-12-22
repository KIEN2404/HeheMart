package com.example.backend.config;

import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class BaoMatConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .cors(Customizer.withDefaults())
            .csrf(csrf -> csrf.disable())
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(quyen -> quyen
                .requestMatchers("/error").permitAll()
                // Thu ngân được xem dữ liệu cần cho bán hàng và nhập hàng
                .requestMatchers(HttpMethod.GET,
                        "/api/danh-muc/**",
                        "/api/hang-hoa/de-ban",
                        "/api/khach-hang/tim-kiem").hasAnyRole("QUAN_LY", "THU_NGAN")
                // Chỉ quản lý
                .requestMatchers(
                        "/api/tong-quan/**",
                        "/api/danh-muc/**",
                        "/api/hang-hoa/**",
                        "/api/khach-hang/**",
                        "/api/nhan-vien/**").hasRole("QUAN_LY")
                // Còn lại: đăng nhập là dùng được
                .anyRequest().authenticated())
            // Trả mã 401, không để trình duyệt tự bật hộp đăng nhập
            .httpBasic(basic -> basic.authenticationEntryPoint(
                    (request, response, loi) -> response.setStatus(401)));
        return http.build();
    }

    // Cho phép React gọi API
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration cors = new CorsConfiguration();
        cors.setAllowedOrigins(List.of("http://localhost:5173", "http://localhost:3000"));
        cors.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        cors.setAllowedHeaders(List.of("Authorization", "Content-Type"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", cors);
        return source;
    }
}