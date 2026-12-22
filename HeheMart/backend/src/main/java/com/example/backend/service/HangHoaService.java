package com.example.backend.service;

import com.example.backend.entity.HangHoa;
import com.example.backend.repository.DanhMucRepository;
import com.example.backend.repository.HangHoaRepository;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HangHoaService {

    private final HangHoaRepository hangHoaRepository;
    private final DanhMucRepository danhMucRepository;
    private final EntityManager entityManager;

    public HangHoaService(HangHoaRepository hangHoaRepository,
            DanhMucRepository danhMucRepository,
            EntityManager entityManager) {
        this.hangHoaRepository = hangHoaRepository;
        this.danhMucRepository = danhMucRepository;
        this.entityManager = entityManager;
    }

    public List<HangHoa> layTatCa() {
        return hangHoaRepository.layTatCaMoiNhat();
    }

    public List<HangHoa> timDeBan(String tuKhoa) {
        return hangHoaRepository.timDeBan(tuKhoa);
    }

    public HangHoa timTheoMa(Integer maHangHoa) {
        return hangHoaRepository.findById(maHangHoa)
                .orElseThrow(() -> loi("Không tìm thấy hàng hóa"));
    }

    @Transactional
    public HangHoa them(HangHoa duLieu) {
        kiemTra(duLieu);
        duLieu.setMaHangHoa(null);
        if (duLieu.getGiaNhap() == null) {
            duLieu.setGiaNhap(BigDecimal.ZERO);
        }
        if (duLieu.getDangBan() == null) {
            duLieu.setDangBan(true);
        }
        HangHoa hangHoa = hangHoaRepository.save(duLieu);
        entityManager.flush();
        entityManager.refresh(hangHoa); // lấy SoLuongTon, NgayTao từ database
        return hangHoa;
    }

    public HangHoa sua(Integer maHangHoa, HangHoa duLieu) {
        kiemTra(duLieu);
        HangHoa hangHoa = timTheoMa(maHangHoa);
        hangHoa.setMaDanhMuc(duLieu.getMaDanhMuc());
        hangHoa.setTenHangHoa(duLieu.getTenHangHoa());
        hangHoa.setDonViTinh(duLieu.getDonViTinh());
        hangHoa.setGiaBan(duLieu.getGiaBan());
        if (duLieu.getDangBan() != null) {
            hangHoa.setDangBan(duLieu.getDangBan());
        }
        return hangHoaRepository.save(hangHoa);
    }

    // Không xóa hẳn để giữ lịch sử bán hàng, nhập hàng
    public void xoa(Integer maHangHoa) {
        HangHoa hangHoa = timTheoMa(maHangHoa);
        hangHoa.setDangBan(false);
        hangHoaRepository.save(hangHoa);
    }

    private void kiemTra(HangHoa h) {
        if (h.getTenHangHoa() == null || h.getTenHangHoa().isBlank()) {
            throw loi("Tên hàng hóa không được để trống");
        }
        if (h.getDonViTinh() == null || h.getDonViTinh().isBlank()) {
            throw loi("Đơn vị tính không được để trống");
        }
        if (h.getGiaBan() == null || h.getGiaBan().signum() < 0) {
            throw loi("Giá bán không hợp lệ");
        }
        if (h.getMaDanhMuc() == null || !danhMucRepository.existsById(h.getMaDanhMuc())) {
            throw loi("Danh mục không tồn tại");
        }
    }

    private ResponseStatusException loi(String thongBao) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, thongBao);
    }
}