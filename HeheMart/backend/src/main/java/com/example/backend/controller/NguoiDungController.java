package com.example.backend.controller;

import com.example.backend.entity.NguoiDung;
import com.example.backend.service.NguoiDungService;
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
@RequestMapping("/api/nhan-vien")
public class NguoiDungController {

    private final NguoiDungService nguoiDungService;

    public NguoiDungController(NguoiDungService nguoiDungService) {
        this.nguoiDungService = nguoiDungService;
    }

    @GetMapping
    public List<NguoiDung> layTatCa() {
        return nguoiDungService.layTatCa();
    }

    @PostMapping
    public NguoiDung them(@RequestBody NguoiDung duLieu) {
        return nguoiDungService.them(duLieu);
    }

    @PutMapping("/{ma}")
    public NguoiDung sua(@PathVariable("ma") Integer ma, @RequestBody NguoiDung duLieu) {
        return nguoiDungService.sua(ma, duLieu);
    }

    @DeleteMapping("/{ma}")
    public void xoa(@PathVariable("ma") Integer ma) {
        nguoiDungService.xoa(ma);
    }
}