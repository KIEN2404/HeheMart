package com.example.backend.entity;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
// JSON dùng đúng tên trường (MaHangHoa, không bị đổi thành maHangHoa)
@JsonAutoDetect(
        fieldVisibility = JsonAutoDetect.Visibility.ANY,
        getterVisibility = JsonAutoDetect.Visibility.NONE,
        isGetterVisibility = JsonAutoDetect.Visibility.NONE,
        setterVisibility = JsonAutoDetect.Visibility.NONE)
public class DonHang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer MaDonHang;

    private Integer MaNguoiDung;

    // null = khách lẻ
    private Integer MaKhachHang;

    @Column(insertable = false, updatable = false) // trigger tự tính
    private BigDecimal TongTienHang;

    private BigDecimal GiamGia = BigDecimal.ZERO;

    private BigDecimal ThuThem = BigDecimal.ZERO;

    @Column(insertable = false, updatable = false) // database tự tính
    private BigDecimal ThanhToan;

    private String PhuongThuc;

    @Column(insertable = false, updatable = false)
    private LocalDateTime NgayTao;

    public Integer getMaDonHang() {
        return MaDonHang;
    }

    public void setMaDonHang(Integer MaDonHang) {
        this.MaDonHang = MaDonHang;
    }

    public Integer getMaNguoiDung() {
        return MaNguoiDung;
    }

    public void setMaNguoiDung(Integer MaNguoiDung) {
        this.MaNguoiDung = MaNguoiDung;
    }

    public Integer getMaKhachHang() {
        return MaKhachHang;
    }

    public void setMaKhachHang(Integer MaKhachHang) {
        this.MaKhachHang = MaKhachHang;
    }

    public BigDecimal getTongTienHang() {
        return TongTienHang;
    }

    public void setTongTienHang(BigDecimal TongTienHang) {
        this.TongTienHang = TongTienHang;
    }

    public BigDecimal getGiamGia() {
        return GiamGia;
    }

    public void setGiamGia(BigDecimal GiamGia) {
        this.GiamGia = GiamGia;
    }

    public BigDecimal getThuThem() {
        return ThuThem;
    }

    public void setThuThem(BigDecimal ThuThem) {
        this.ThuThem = ThuThem;
    }

    public BigDecimal getThanhToan() {
        return ThanhToan;
    }

    public void setThanhToan(BigDecimal ThanhToan) {
        this.ThanhToan = ThanhToan;
    }

    public String getPhuongThuc() {
        return PhuongThuc;
    }

    public void setPhuongThuc(String PhuongThuc) {
        this.PhuongThuc = PhuongThuc;
    }

    public LocalDateTime getNgayTao() {
        return NgayTao;
    }

    public void setNgayTao(LocalDateTime NgayTao) {
        this.NgayTao = NgayTao;
    }
}