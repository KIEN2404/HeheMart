package com.example.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.backend.entity.DanhMuc;

public interface DanhMucRepository extends JpaRepository<DanhMuc, Integer> {

    @Query("SELECT COUNT(d) FROM DanhMuc d WHERE d.TenDanhMuc = :tenDanhMuc")
    long demTheoTen(@Param("tenDanhMuc") String tenDanhMuc);
}