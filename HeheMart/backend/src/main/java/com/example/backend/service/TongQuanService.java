package com.example.backend.service;

import com.example.backend.repository.ChiTietDonHangRepository;
import com.example.backend.repository.DonHangRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class TongQuanService {

    private final DonHangRepository donHangRepository;
    private final ChiTietDonHangRepository chiTietDonHangRepository;

    public TongQuanService(DonHangRepository donHangRepository,
            ChiTietDonHangRepository chiTietDonHangRepository) {
        this.donHangRepository = donHangRepository;
        this.chiTietDonHangRepository = chiTietDonHangRepository;
    }

    public Map<String, Object> thongKeTrongNgay() {
        LocalDateTime tuNgay = LocalDate.now().atStartOfDay();
        LocalDateTime denNgay = tuNgay.plusDays(1);

        return Map.of(
                "SoDonHang", donHangRepository.timTheoThoiGian(tuNgay, denNgay).size(),
                "SoHangBanRa", chiTietDonHangRepository.tongSoLuongBan(tuNgay, denNgay),
                "TienMat", donHangRepository.tongTienTheoPhuongThuc("TIEN_MAT", tuNgay, denNgay),
                "ChuyenKhoan", donHangRepository.tongTienTheoPhuongThuc("CHUYEN_KHOAN", tuNgay, denNgay),
                "BanChay", chiTietDonHangRepository.thongKeBanChay(tuNgay, denNgay).stream().limit(5).toList());
    }
}