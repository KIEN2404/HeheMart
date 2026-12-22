package com.example.backend.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.backend.entity.HangHoa;

public interface HangHoaRepository extends JpaRepository<HangHoa, Integer> {

    @Query("SELECT h FROM HangHoa h ORDER BY h.NgayTao DESC")
    List<HangHoa> layTatCaMoiNhat();

    @Query("SELECT h FROM HangHoa h WHERE h.MaDanhMuc = :maDanhMuc ORDER BY h.NgayTao DESC")
    List<HangHoa> timTheoDanhMuc(@Param("maDanhMuc") Integer maDanhMuc);

    @Query("SELECT h FROM HangHoa h WHERE h.DangBan = true AND h.TenHangHoa LIKE CONCAT('%', :tuKhoa, '%')")
    List<HangHoa> timDeBan(@Param("tuKhoa") String tuKhoa);
}