package com.example.backend.controller;

import com.example.backend.entity.NhapHang;
import com.example.backend.service.DangNhapService;
import com.example.backend.service.NhapHangService;
import java.security.Principal;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/nhap-hang")
public class NhapHangController {

    private final NhapHangService nhapHangService;
    private final DangNhapService dangNhapService;

    public NhapHangController(NhapHangService nhapHangService,
            DangNhapService dangNhapService) {
        this.nhapHangService = nhapHangService;
        this.dangNhapService = dangNhapService;
    }

    @GetMapping
    public List<NhapHang> layTatCa() {
        return nhapHangService.layTatCa();
    }

    @PostMapping
    public NhapHang nhapHang(@RequestBody NhapHang duLieu, Principal taiKhoan) {
        // Người nhập là tài khoản đang đăng nhập
        duLieu.setMaNguoiDung(dangNhapService.layNguoiDung(taiKhoan.getName()).getMaNguoiDung());
        return nhapHangService.nhapHang(duLieu);
    }
}