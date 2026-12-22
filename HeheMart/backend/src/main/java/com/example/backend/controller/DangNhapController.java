package com.example.backend.controller;

import com.example.backend.entity.NguoiDung;
import com.example.backend.service.DangNhapService;
import java.security.Principal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dang-nhap")
public class DangNhapController {

    private final DangNhapService dangNhapService;

    public DangNhapController(DangNhapService dangNhapService) {
        this.dangNhapService = dangNhapService;
    }

    // Đăng nhập đúng thì trả về thông tin và vai trò của người dùng
    @GetMapping
    public NguoiDung layThongTin(Principal taiKhoan) {
        return dangNhapService.layNguoiDung(taiKhoan.getName());
    }
}