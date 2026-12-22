package com.example.backend.controller;

import com.example.backend.entity.KhachHang;
import com.example.backend.service.KhachHangService;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/khach-hang")
public class KhachHangController {

    private final KhachHangService khachHangService;

    public KhachHangController(KhachHangService khachHangService) {
        this.khachHangService = khachHangService;
    }

    @GetMapping
    public List<KhachHang> layTatCa() {
        return khachHangService.layTatCa();
    }

    @PostMapping
    public KhachHang them(@RequestBody KhachHang duLieu) {
        return khachHangService.them(duLieu);
    }

    @PutMapping("/{ma}")
    public KhachHang sua(@PathVariable("ma") Integer ma, @RequestBody KhachHang duLieu) {
        return khachHangService.sua(ma, duLieu);
    }

    @DeleteMapping("/{ma}")
    public void xoa(@PathVariable("ma") Integer ma) {
        khachHangService.xoa(ma);
    }

    @GetMapping("/tim-kiem")
    public List<KhachHang> timKiem(@RequestParam(name = "tuKhoa", defaultValue = "") String tuKhoa) {
        return khachHangService.timKiem(tuKhoa);
    }
}