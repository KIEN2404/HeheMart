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
public class NhapHang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer MaNhapHang;

    private Integer MaHangHoa;

    private Integer MaNguoiDung;

    private Integer SoLuong;

    private BigDecimal GiaNhap;

    @Column(insertable = false, updatable = false) // database tự tính
    private BigDecimal TongTien;

    private String GhiChu;

    @Column(insertable = false, updatable = false)
    private LocalDateTime NgayNhap;

    public Integer getMaNhapHang() {
        return MaNhapHang;
    }

    public void setMaNhapHang(Integer MaNhapHang) {
        this.MaNhapHang = MaNhapHang;
    }

    public Integer getMaHangHoa() {
        return MaHangHoa;
    }

    public void setMaHangHoa(Integer MaHangHoa) {
        this.MaHangHoa = MaHangHoa;
    }

    public Integer getMaNguoiDung() {
        return MaNguoiDung;
    }

    public void setMaNguoiDung(Integer MaNguoiDung) {
        this.MaNguoiDung = MaNguoiDung;
    }

    public Integer getSoLuong() {
        return SoLuong;
    }

    public void setSoLuong(Integer SoLuong) {
        this.SoLuong = SoLuong;
    }

    public BigDecimal getGiaNhap() {
        return GiaNhap;
    }

    public void setGiaNhap(BigDecimal GiaNhap) {
        this.GiaNhap = GiaNhap;
    }

    public BigDecimal getTongTien() {
        return TongTien;
    }

    public void setTongTien(BigDecimal TongTien) {
        this.TongTien = TongTien;
    }

    public String getGhiChu() {
        return GhiChu;
    }

    public void setGhiChu(String GhiChu) {
        this.GhiChu = GhiChu;
    }

    public LocalDateTime getNgayNhap() {
        return NgayNhap;
    }

    public void setNgayNhap(LocalDateTime NgayNhap) {
        this.NgayNhap = NgayNhap;
    }
}