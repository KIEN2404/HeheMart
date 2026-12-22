package com.example.backend.repository;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.backend.entity.ChiTietDonHang;

public interface ChiTietDonHangRepository extends JpaRepository<ChiTietDonHang, Integer> {

    @Query("SELECT c FROM ChiTietDonHang c WHERE c.MaDonHang = :maDonHang")
    List<ChiTietDonHang> timTheoDonHang(@Param("maDonHang") Integer maDonHang);

    @Query("SELECT COALESCE(SUM(c.SoLuong), 0) FROM ChiTietDonHang c, DonHang d WHERE c.MaDonHang = d.MaDonHang AND d.NgayTao >= :tuNgay AND d.NgayTao < :denNgay")
    long tongSoLuongBan(@Param("tuNgay") LocalDateTime tuNgay, @Param("denNgay") LocalDateTime denNgay);
}