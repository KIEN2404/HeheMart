package com.example.backend.service;

import com.example.backend.entity.KhachHang;
import com.example.backend.repository.KhachHangRepository;
import jakarta.persistence.EntityManager;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

@Service
public class KhachHangService {

    private final KhachHangRepository khachHangRepository;
    private final EntityManager entityManager;

    public KhachHangService(KhachHangRepository khachHangRepository,
            EntityManager entityManager) {
        this.khachHangRepository = khachHangRepository;
        this.entityManager = entityManager;
    }

    public List<KhachHang> layTatCa() {
        return khachHangRepository.findAll();
    }

    public List<KhachHang> timKiem(String tuKhoa) {
        return khachHangRepository.timKiem(tuKhoa);
    }

    public KhachHang timTheoMa(Integer maKhachHang) {
        return khachHangRepository.findById(maKhachHang)
                .orElseThrow(() -> loi("Không tìm thấy khách hàng"));
    }

    @Transactional
    public KhachHang them(KhachHang duLieu) {
        kiemTra(duLieu, null);
        duLieu.setMaKhachHang(null);
        KhachHang khachHang = khachHangRepository.save(duLieu);
        entityManager.flush();
        entityManager.refresh(khachHang);
        return khachHang;
    }

    public KhachHang sua(Integer maKhachHang, KhachHang duLieu) {
        KhachHang khachHang = timTheoMa(maKhachHang);
        kiemTra(duLieu, maKhachHang);
        khachHang.setHoTen(duLieu.getHoTen());
        khachHang.setSoDienThoai(duLieu.getSoDienThoai());
        khachHang.setDiaChi(duLieu.getDiaChi());
        return khachHangRepository.save(khachHang);
    }

    public void xoa(Integer maKhachHang) {
        khachHangRepository.delete(timTheoMa(maKhachHang));
    }

    private void kiemTra(KhachHang k, Integer maDangSua) {
        if (k.getHoTen() == null || k.getHoTen().isBlank()) {
            throw loi("Họ tên không được để trống");
        }
        if (k.getSoDienThoai() == null || k.getSoDienThoai().isBlank()) {
            throw loi("Số điện thoại không được để trống");
        }
        khachHangRepository.timTheoSoDienThoai(k.getSoDienThoai()).ifPresent(cu -> {
            if (!cu.getMaKhachHang().equals(maDangSua)) {
                throw loi("Số điện thoại đã tồn tại");
            }
        });
    }

    private ResponseStatusException loi(String thongBao) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, thongBao);
    }
}