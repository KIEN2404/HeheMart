package com.example.backend.service;

import com.example.backend.entity.NguoiDung;
import com.example.backend.repository.NguoiDungRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class DangNhapService implements UserDetailsService {

    private final NguoiDungRepository nguoiDungRepository;

    public DangNhapService(NguoiDungRepository nguoiDungRepository) {
        this.nguoiDungRepository = nguoiDungRepository;
    }

    public NguoiDung layNguoiDung(String tenDangNhap) {
        return nguoiDungRepository.timTheoTenDangNhap(tenDangNhap)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy tài khoản"));
    }

    // Spring Security gọi hàm này để kiểm tra đăng nhập
    @Override
    public UserDetails loadUserByUsername(String tenDangNhap) {
        NguoiDung nguoiDung = layNguoiDung(tenDangNhap);
        return User.withUsername(nguoiDung.getTenDangNhap())
                .password(nguoiDung.getMatKhau())
                .roles(nguoiDung.getVaiTro())
                .disabled(!nguoiDung.getDangHoatDong())
                .build();
    }
}