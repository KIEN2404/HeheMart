package com.example.backend.repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.backend.entity.DonHang;

public interface DonHangRepository extends JpaRepository<DonHang, Integer> {

    @Query("SELECT d FROM DonHang d WHERE d.NgayTao >= :tuNgay AND d.NgayTao < :denNgay ORDER BY d.NgayTao DESC")
    List<DonHang> timTheoThoiGian(@Param("tuNgay") LocalDateTime tuNgay, @Param("denNgay") LocalDateTime denNgay);

    @Query("SELECT COALESCE(SUM(d.ThanhToan), 0) FROM DonHang d WHERE d.PhuongThuc = :phuongThuc AND d.NgayTao >= :tuNgay AND d.NgayTao < :denNgay")
    BigDecimal tongTienTheoPhuongThuc(@Param("phuongThuc") String phuongThuc, @Param("tuNgay") LocalDateTime tuNgay, @Param("denNgay") LocalDateTime denNgay);
}