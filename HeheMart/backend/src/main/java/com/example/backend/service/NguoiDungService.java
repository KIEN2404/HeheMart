package com.example.backend.service;

import com.example.backend.entity.NguoiDung;
import com.example.backend.repository.NguoiDungRepository;
import jakarta.persistence.EntityManager;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NguoiDungService {

    private final NguoiDungRepository nguoiDungRepository;
    private final EntityManager entityManager;
    private final PasswordEncoder passwordEncoder;

    public NguoiDungService(NguoiDungRepository nguoiDungRepository,
            EntityManager entityManager,
            PasswordEncoder passwordEncoder) {
        this.nguoiDungRepository = nguoiDungRepository;
        this.entityManager = entityManager;
        this.passwordEncoder = passwordEncoder;
    }

    public List<NguoiDung> layTatCa() {
        return nguoiDungRepository.findAll();
    }

    public NguoiDung timTheoMa(Integer maNguoiDung) {
        return nguoiDungRepository.findById(maNguoiDung)
                .orElseThrow(() -> loi("Không tìm thấy nhân viên"));
    }

    @Transactional
    public NguoiDung them(NguoiDung duLieu) {
        kiemTra(duLieu);
        if (duLieu.getTenDangNhap() == null || duLieu.getTenDangNhap().isBlank()) {
            throw loi("Tên đăng nhập không được để trống");
        }
        if (duLieu.getMatKhau() == null || duLieu.getMatKhau().isBlank()) {
            throw loi("Mật khẩu không được để trống");
        }
        if (nguoiDungRepository.timTheoTenDangNhap(duLieu.getTenDangNhap()).isPresent()) {
            throw loi("Tên đăng nhập đã tồn tại");
        }
        duLieu.setMaNguoiDung(null);
        duLieu.setDangHoatDong(true);
        duLieu.setMatKhau(passwordEncoder.encode(duLieu.getMatKhau()));
        NguoiDung nguoiDung = nguoiDungRepository.save(duLieu);
        entityManager.flush();
        entityManager.refresh(nguoiDung);
        return nguoiDung;
    }

    public NguoiDung sua(Integer maNguoiDung, NguoiDung duLieu) {
        kiemTra(duLieu);
        NguoiDung nguoiDung = timTheoMa(maNguoiDung);
        nguoiDung.setHoTen(duLieu.getHoTen());
        nguoiDung.setSoDienThoai(duLieu.getSoDienThoai());
        nguoiDung.setVaiTro(duLieu.getVaiTro());
        if (duLieu.getDangHoatDong() != null) {
            nguoiDung.setDangHoatDong(duLieu.getDangHoatDong());
        }
        // Chỉ đổi mật khẩu khi có nhập mật khẩu mới
        if (duLieu.getMatKhau() != null && !duLieu.getMatKhau().isBlank()) {
            nguoiDung.setMatKhau(passwordEncoder.encode(duLieu.getMatKhau()));
        }
        return nguoiDungRepository.save(nguoiDung);
    }

    // Khóa tài khoản thay vì xóa, để giữ lịch sử đơn hàng
    public void xoa(Integer maNguoiDung) {
        NguoiDung nguoiDung = timTheoMa(maNguoiDung);
        nguoiDung.setDangHoatDong(false);
        nguoiDungRepository.save(nguoiDung);
    }

    private void kiemTra(NguoiDung n) {
        if (n.getHoTen() == null || n.getHoTen().isBlank()) {
            throw loi("Họ tên không được để trống");
        }
        if (!"QUAN_LY".equals(n.getVaiTro()) && !"THU_NGAN".equals(n.getVaiTro())) {
            throw loi("Vai trò không hợp lệ");
        }
    }

    private ResponseStatusException loi(String thongBao) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, thongBao);
    }
}