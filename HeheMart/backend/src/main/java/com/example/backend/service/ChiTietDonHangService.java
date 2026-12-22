package com.example.backend.service;

import com.example.backend.entity.ChiTietDonHang;
import com.example.backend.repository.ChiTietDonHangRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ChiTietDonHangService {

    private final ChiTietDonHangRepository chiTietDonHangRepository;

    public ChiTietDonHangService(ChiTietDonHangRepository chiTietDonHangRepository) {
        this.chiTietDonHangRepository = chiTietDonHangRepository;
    }

    public List<ChiTietDonHang> layTheoDonHang(Integer maDonHang) {
        return chiTietDonHangRepository.timTheoDonHang(maDonHang);
    }
}