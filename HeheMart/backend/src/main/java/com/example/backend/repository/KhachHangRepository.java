package com.example.backend.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.backend.entity.KhachHang;

public interface KhachHangRepository extends JpaRepository<KhachHang, Integer> {

    @Query("SELECT k FROM KhachHang k WHERE k.SoDienThoai = :soDienThoai")
    Optional<KhachHang> timTheoSoDienThoai(@Param("soDienThoai") String soDienThoai);

    @Query("SELECT k FROM KhachHang k WHERE k.HoTen LIKE CONCAT('%', :tuKhoa, '%') OR k.SoDienThoai LIKE CONCAT('%', :tuKhoa, '%')")
    List<KhachHang> timKiem(@Param("tuKhoa") String tuKhoa);
}