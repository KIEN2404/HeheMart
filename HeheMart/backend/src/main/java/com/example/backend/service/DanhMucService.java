package com.example.backend.service;

import com.example.backend.entity.DanhMuc;
import com.example.backend.repository.DanhMucRepository;
import com.example.backend.repository.HangHoaRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class DanhMucService {

    private final DanhMucRepository danhMucRepository;
    private final HangHoaRepository hangHoaRepository;

    public DanhMucService(DanhMucRepository danhMucRepository,
            HangHoaRepository hangHoaRepository) {
        this.danhMucRepository = danhMucRepository;
        this.hangHoaRepository = hangHoaRepository;
    }

    public List<DanhMuc> layTatCa() {
        return danhMucRepository.findAll();
    }

    public DanhMuc them(DanhMuc duLieu) {
        kiemTraTen(duLieu.getTenDanhMuc());
        duLieu.setMaDanhMuc(null);
        return danhMucRepository.save(duLieu);
    }

    public DanhMuc sua(Integer maDanhMuc, DanhMuc duLieu) {
        DanhMuc danhMuc = timTheoMa(maDanhMuc);
        if (!danhMuc.getTenDanhMuc().equalsIgnoreCase(duLieu.getTenDanhMuc())) {
            kiemTraTen(duLieu.getTenDanhMuc());
        }
        danhMuc.setTenDanhMuc(duLieu.getTenDanhMuc());
        danhMuc.setMoTa(duLieu.getMoTa());
        return danhMucRepository.save(danhMuc);
    }

    public void xoa(Integer maDanhMuc) {
        DanhMuc danhMuc = timTheoMa(maDanhMuc);
        if (!hangHoaRepository.timTheoDanhMuc(maDanhMuc).isEmpty()) {
            throw loi("Danh mục đang có hàng hóa, không thể xóa");
        }
        danhMucRepository.delete(danhMuc);
    }

    public DanhMuc timTheoMa(Integer maDanhMuc) {
        return danhMucRepository.findById(maDanhMuc)
                .orElseThrow(() -> loi("Không tìm thấy danh mục"));
    }

    private void kiemTraTen(String ten) {
        if (ten == null || ten.isBlank()) {
            throw loi("Tên danh mục không được để trống");
        }
        if (danhMucRepository.demTheoTen(ten) > 0) {
            throw loi("Tên danh mục đã tồn tại");
        }
    }

    private ResponseStatusException loi(String thongBao) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, thongBao);
    }
}