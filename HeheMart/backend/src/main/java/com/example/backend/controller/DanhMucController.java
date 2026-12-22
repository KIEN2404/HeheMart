package com.example.backend.controller;

import com.example.backend.entity.DanhMuc;
import com.example.backend.service.DanhMucService;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/danh-muc")
public class DanhMucController {

    private final DanhMucService danhMucService;

    public DanhMucController(DanhMucService danhMucService) {
        this.danhMucService = danhMucService;
    }

    @GetMapping
    public List<DanhMuc> layTatCa() {
        return danhMucService.layTatCa();
    }

    @PostMapping
    public DanhMuc them(@RequestBody DanhMuc duLieu) {
        return danhMucService.them(duLieu);
    }

    @PutMapping("/{ma}")
    public DanhMuc sua(@PathVariable("ma") Integer ma, @RequestBody DanhMuc duLieu) {
        return danhMucService.sua(ma, duLieu);
    }

    @DeleteMapping("/{ma}")
    public void xoa(@PathVariable("ma") Integer ma) {
        danhMucService.xoa(ma);
    }
}