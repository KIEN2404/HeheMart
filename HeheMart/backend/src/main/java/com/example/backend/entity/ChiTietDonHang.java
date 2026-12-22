package com.example.backend.entity;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
// JSON dùng đúng tên trường (MaHangHoa, không bị đổi thành maHangHoa)
@JsonAutoDetect(
        fieldVisibility = JsonAutoDetect.Visibility.ANY,
        getterVisibility = JsonAutoDetect.Visibility.NONE,
        isGetterVisibility = JsonAutoDetect.Visibility.NONE,
        setterVisibility = JsonAutoDetect.Visibility.NONE)
public class ChiTietDonHang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer MaChiTiet;

    private Integer MaDonHang;

    private Integer MaHangHoa;

    private Integer SoLuong;

    private BigDecimal DonGia;

    @Column(insertable = false, updatable = false) // database tự tính
    private BigDecimal ThanhTien;

    public Integer getMaChiTiet() {
        return MaChiTiet;
    }

    public void setMaChiTiet(Integer MaChiTiet) {
        this.MaChiTiet = MaChiTiet;
    }

    public Integer getMaDonHang() {
        return MaDonHang;
    }

    public void setMaDonHang(Integer MaDonHang) {
        this.MaDonHang = MaDonHang;
    }

    public Integer getMaHangHoa() {
        return MaHangHoa;
    }

    public void setMaHangHoa(Integer MaHangHoa) {
        this.MaHangHoa = MaHangHoa;
    }

    public Integer getSoLuong() {
        return SoLuong;
    }

    public void setSoLuong(Integer SoLuong) {
        this.SoLuong = SoLuong;
    }

    public BigDecimal getDonGia() {
        return DonGia;
    }

    public void setDonGia(BigDecimal DonGia) {
        this.DonGia = DonGia;
    }

    public BigDecimal getThanhTien() {
        return ThanhTien;
    }

    public void setThanhTien(BigDecimal ThanhTien) {
        this.ThanhTien = ThanhTien;
    }
}