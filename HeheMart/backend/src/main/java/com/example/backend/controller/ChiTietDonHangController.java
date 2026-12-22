package com.example.backend.controller;

import com.example.backend.entity.ChiTietDonHang;
import com.example.backend.service.ChiTietDonHangService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/don-hang/{ma}/chi-tiet")
public class ChiTietDonHangController {

    private final ChiTietDonHangService chiTietDonHangService;

    public ChiTietDonHangController(ChiTietDonHangService chiTietDonHangService) {
        this.chiTietDonHangService = chiTietDonHangService;
    }

    @GetMapping
    public List<ChiTietDonHang> layTheoDonHang(@PathVariable("ma") Integer ma) {
        return chiTietDonHangService.layTheoDonHang(ma);
    }
}