package com.example.backend.controller;

import com.example.backend.entity.ChiTietDonHang;
import com.example.backend.entity.DonHang;
import com.example.backend.service.ChiTietDonHangService;
import com.example.backend.service.DangNhapService;
import com.example.backend.service.DonHangService;
import java.security.Principal;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/don-hang")
public class DonHangController {

    private final DonHangService donHangService;
    private final ChiTietDonHangService chiTietDonHangService;
    private final DangNhapService dangNhapService;

    public DonHangController(DonHangService donHangService,
            ChiTietDonHangService chiTietDonHangService,
            DangNhapService dangNhapService) {
        this.donHangService = donHangService;
        this.chiTietDonHangService = chiTietDonHangService;
        this.dangNhapService = dangNhapService;
    }

    // Dữ liệu màn hình bán hàng gửi lên
    public record YeuCauThanhToan(DonHang DonHang, List<ChiTietDonHang> ChiTiet) {
    }

    @GetMapping
    public List<DonHang> layDonHangTrongNgay() {
        return donHangService.layDonHangTrongNgay();
    }

    @GetMapping("/{ma}")
    public DonHang timTheoMa(@PathVariable("ma") Integer ma) {
        return donHangService.timTheoMa(ma);
    }

    @PostMapping
    public Map<String, Object> thanhToan(@RequestBody YeuCauThanhToan yeuCau, Principal taiKhoan) {
        DonHang donHang = yeuCau.DonHang();
        if (donHang == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Thiếu thông tin đơn hàng");
        }
        donHang.setMaNguoiDung(dangNhapService.layNguoiDung(taiKhoan.getName()).getMaNguoiDung());

        DonHang daLuu = donHangService.thanhToan(donHang, yeuCau.ChiTiet());

        // Trả về thông tin hóa đơn
        return Map.of(
                "DonHang", daLuu,
                "ChiTiet", chiTietDonHangService.layTheoDonHang(daLuu.getMaDonHang()));
    }
}