package com.example.backend.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.backend.entity.NguoiDung;

public interface NguoiDungRepository extends JpaRepository<NguoiDung, Integer> {

    @Query("SELECT n FROM NguoiDung n WHERE n.TenDangNhap = :tenDangNhap")
    Optional<NguoiDung> timTheoTenDangNhap(@Param("tenDangNhap") String tenDangNhap);
}