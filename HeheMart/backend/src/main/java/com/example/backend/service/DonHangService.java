package com.example.backend.service;

import com.example.backend.entity.ChiTietDonHang;
import com.example.backend.entity.DonHang;
import com.example.backend.entity.HangHoa;
import com.example.backend.repository.ChiTietDonHangRepository;
import com.example.backend.repository.DonHangRepository;
import com.example.backend.repository.HangHoaRepository;
import com.example.backend.repository.KhachHangRepository;
import com.example.backend.repository.NguoiDungRepository;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DonHangService {

    private final DonHangRepository donHangRepository;
    private final ChiTietDonHangRepository chiTietDonHangRepository;
    private final HangHoaRepository hangHoaRepository;
    private final KhachHangRepository khachHangRepository;
    private final NguoiDungRepository nguoiDungRepository;
    private final EntityManager entityManager;

    public DonHangService(DonHangRepository donHangRepository,
            ChiTietDonHangRepository chiTietDonHangRepository,
            HangHoaRepository hangHoaRepository,
            KhachHangRepository khachHangRepository,
            NguoiDungRepository nguoiDungRepository,
            EntityManager entityManager) {
        this.donHangRepository = donHangRepository;
        this.chiTietDonHangRepository = chiTietDonHangRepository;
        this.hangHoaRepository = hangHoaRepository;
        this.khachHangRepository = khachHangRepository;
        this.nguoiDungRepository = nguoiDungRepository;
        this.entityManager = entityManager;
    }

    public List<DonHang> layDonHangTrongNgay() {
        LocalDateTime tuNgay = LocalDate.now().atStartOfDay();
        return donHangRepository.timTheoThoiGian(tuNgay, tuNgay.plusDays(1));
    }

    public DonHang timTheoMa(Integer maDonHang) {
        return donHangRepository.findById(maDonHang)
                .orElseThrow(() -> loi("Không tìm thấy đơn hàng"));
    }

    // Có lỗi ở bất kỳ bước nào thì hủy toàn bộ đơn hàng
    @Transactional
    public DonHang thanhToan(DonHang donHang, List<ChiTietDonHang> danhSach) {
        kiemTraThongTin(donHang, danhSach);

        // Gộp các dòng trùng hàng hóa: mã hàng -> tổng số lượng
        Map<Integer, Integer> gioHang = new LinkedHashMap<>();
        for (ChiTietDonHang dong : danhSach) {
            if (dong.getMaHangHoa() == null || dong.getSoLuong() == null || dong.getSoLuong() <= 0) {
                throw loi("Hàng hóa hoặc số lượng không hợp lệ");
            }
            gioHang.merge(dong.getMaHangHoa(), dong.getSoLuong(), Integer::sum);
        }

        // Giá bán lấy từ database, không lấy từ giao diện gửi lên
        List<ChiTietDonHang> chiTietMoi = new ArrayList<>();
        BigDecimal tongTienHang = BigDecimal.ZERO;
        for (Map.Entry<Integer, Integer> muc : gioHang.entrySet()) {
            HangHoa hangHoa = hangHoaRepository.findById(muc.getKey())
                    .orElseThrow(() -> loi("Không tìm thấy hàng hóa"));
            if (!hangHoa.getDangBan()) {
                throw loi(hangHoa.getTenHangHoa() + " đã ngừng bán");
            }
            if (hangHoa.getSoLuongTon() < muc.getValue()) {
                throw loi(hangHoa.getTenHangHoa() + " không đủ tồn kho");
            }
            ChiTietDonHang chiTiet = new ChiTietDonHang();
            chiTiet.setMaHangHoa(hangHoa.getMaHangHoa());
            chiTiet.setSoLuong(muc.getValue());
            chiTiet.setDonGia(hangHoa.getGiaBan());
            chiTietMoi.add(chiTiet);
            tongTienHang = tongTienHang.add(hangHoa.getGiaBan().multiply(BigDecimal.valueOf(muc.getValue())));
        }

        if (donHang.getGiamGia().compareTo(tongTienHang.add(donHang.getThuThem())) > 0) {
            throw loi("Giảm giá lớn hơn số tiền phải trả");
        }

        donHang.setMaDonHang(null);
        DonHang daLuu = donHangRepository.save(donHang);
        for (ChiTietDonHang chiTiet : chiTietMoi) {
            chiTiet.setMaDonHang(daLuu.getMaDonHang());
            chiTietDonHangRepository.save(chiTiet);
        }

        // Đọc lại các giá trị do trigger tính
        entityManager.flush();
        entityManager.refresh(daLuu);
        return daLuu;
    }

    private void kiemTraThongTin(DonHang d, List<ChiTietDonHang> danhSach) {
        if (danhSach == null || danhSach.isEmpty()) {
            throw loi("Đơn hàng chưa có mặt hàng");
        }
        if (d.getMaNguoiDung() == null || !nguoiDungRepository.existsById(d.getMaNguoiDung())) {
            throw loi("Nhân viên không tồn tại");
        }
        if (d.getMaKhachHang() != null && !khachHangRepository.existsById(d.getMaKhachHang())) {
            throw loi("Khách hàng không tồn tại");
        }
        if (!"TIEN_MAT".equals(d.getPhuongThuc()) && !"CHUYEN_KHOAN".equals(d.getPhuongThuc())) {
            throw loi("Phương thức thanh toán không hợp lệ");
        }
        if (d.getGiamGia() == null) {
            d.setGiamGia(BigDecimal.ZERO);
        }
        if (d.getThuThem() == null) {
            d.setThuThem(BigDecimal.ZERO);
        }
        if (d.getGiamGia().signum() < 0 || d.getThuThem().signum() < 0) {
            throw loi("Giảm giá và thu thêm không được âm");
        }
    }

    private ResponseStatusException loi(String thongBao) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, thongBao);
    }
}