package com.example.backend.controller;

import com.example.backend.entity.HangHoa;
import com.example.backend.service.HangHoaService;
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
@RequestMapping("/api/hang-hoa")
public class HangHoaController {

    private final HangHoaService hangHoaService;

    public HangHoaController(HangHoaService hangHoaService) {
        this.hangHoaService = hangHoaService;
    }

    @GetMapping
    public List<HangHoa> layTatCa() {
        return hangHoaService.layTatCa();
    }

    @PostMapping
    public HangHoa them(@RequestBody HangHoa duLieu) {
        return hangHoaService.them(duLieu);
    }

    @PutMapping("/{ma}")
    public HangHoa sua(@PathVariable("ma") Integer ma, @RequestBody HangHoa duLieu) {
        return hangHoaService.sua(ma, duLieu);
    }

    @DeleteMapping("/{ma}")
    public void xoa(@PathVariable("ma") Integer ma) {
        hangHoaService.xoa(ma);
    }

    @GetMapping("/de-ban")
    public List<HangHoa> timDeBan(@RequestParam(name = "tuKhoa", defaultValue = "") String tuKhoa) {
        return hangHoaService.timDeBan(tuKhoa);
    }
}
