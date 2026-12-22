package com.example.backend.service;

import com.example.backend.entity.NhapHang;
import com.example.backend.repository.HangHoaRepository;
import com.example.backend.repository.NguoiDungRepository;
import com.example.backend.repository.NhapHangRepository;
import jakarta.persistence.EntityManager;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NhapHangService {

    private final NhapHangRepository nhapHangRepository;
    private final HangHoaRepository hangHoaRepository;
    private final NguoiDungRepository nguoiDungRepository;
    private final EntityManager entityManager;

    public NhapHangService(NhapHangRepository nhapHangRepository,
            HangHoaRepository hangHoaRepository,
            NguoiDungRepository nguoiDungRepository,
            EntityManager entityManager) {
        this.nhapHangRepository = nhapHangRepository;
        this.hangHoaRepository = hangHoaRepository;
        this.nguoiDungRepository = nguoiDungRepository;
        this.entityManager = entityManager;
    }

    public List<NhapHang> layTatCa() {
        return nhapHangRepository.layTatCaMoiNhat();
    }

    // Trigger sẽ tự cộng tồn kho và cập nhật giá nhập
    @Transactional
    public NhapHang nhapHang(NhapHang duLieu) {
        if (duLieu.getSoLuong() == null || duLieu.getSoLuong() <= 0) {
            throw loi("Số lượng phải lớn hơn 0");
        }
        if (duLieu.getGiaNhap() == null || duLieu.getGiaNhap().signum() < 0) {
            throw loi("Giá nhập không hợp lệ");
        }
        if (duLieu.getMaHangHoa() == null || !hangHoaRepository.existsById(duLieu.getMaHangHoa())) {
            throw loi("Hàng hóa không tồn tại");
        }
        if (duLieu.getMaNguoiDung() == null || !nguoiDungRepository.existsById(duLieu.getMaNguoiDung())) {
            throw loi("Nhân viên không tồn tại");
        }
        duLieu.setMaNhapHang(null);
        NhapHang phieuNhap = nhapHangRepository.save(duLieu);
        entityManager.flush();
        entityManager.refresh(phieuNhap);
        return phieuNhap;
    }

    private ResponseStatusException loi(String thongBao) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, thongBao);
    }
}