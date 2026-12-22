package com.example.backend.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.example.backend.entity.NhapHang;

public interface NhapHangRepository extends JpaRepository<NhapHang, Integer> {

    @Query("SELECT n FROM NhapHang n ORDER BY n.NgayNhap DESC")
    List<NhapHang> layTatCaMoiNhat();
}