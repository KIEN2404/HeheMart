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
public class HangHoa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer MaHangHoa;

    private Integer MaDanhMuc;

    private String TenHangHoa;

    private String DonViTinh;

    @Column(updatable = false) // trigger cập nhật khi nhập hàng
    private BigDecimal GiaNhap = BigDecimal.ZERO;

    private BigDecimal GiaBan;

    @Column(insertable = false, updatable = false) // trigger tự tính
    private Integer SoLuongTon;

    private Boolean DangBan = true;

    @Column(insertable = false, updatable = false)
    private LocalDateTime NgayTao;

    public Integer getMaHangHoa() {
        return MaHangHoa;
    }

    public void setMaHangHoa(Integer MaHangHoa) {
        this.MaHangHoa = MaHangHoa;
    }

    public Integer getMaDanhMuc() {
        return MaDanhMuc;
    }

    public void setMaDanhMuc(Integer MaDanhMuc) {
        this.MaDanhMuc = MaDanhMuc;
    }

    public String getTenHangHoa() {
        return TenHangHoa;
    }

    public void setTenHangHoa(String TenHangHoa) {
        this.TenHangHoa = TenHangHoa;
    }

    public String getDonViTinh() {
        return DonViTinh;
    }

    public void setDonViTinh(String DonViTinh) {
        this.DonViTinh = DonViTinh;
    }

    public BigDecimal getGiaNhap() {
        return GiaNhap;
    }

    public void setGiaNhap(BigDecimal GiaNhap) {
        this.GiaNhap = GiaNhap;
    }

    public BigDecimal getGiaBan() {
        return GiaBan;
    }

    public void setGiaBan(BigDecimal GiaBan) {
        this.GiaBan = GiaBan;
    }

    public Integer getSoLuongTon() {
        return SoLuongTon;
    }

    public void setSoLuongTon(Integer SoLuongTon) {
        this.SoLuongTon = SoLuongTon;
    }

    public Boolean getDangBan() {
        return DangBan;
    }

    public void setDangBan(Boolean DangBan) {
        this.DangBan = DangBan;
    }

    public LocalDateTime getNgayTao() {
        return NgayTao;
    }

    public void setNgayTao(LocalDateTime NgayTao) {
        this.NgayTao = NgayTao;
    }
}