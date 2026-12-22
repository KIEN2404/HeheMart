package com.example.backend.controller;

import com.example.backend.service.TongQuanService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tong-quan")
public class TongQuanController {

    private final TongQuanService tongQuanService;

    public TongQuanController(TongQuanService tongQuanService) {
        this.tongQuanService = tongQuanService;
    }

    @GetMapping
    public Map<String, Object> thongKeTrongNgay() {
        return tongQuanService.thongKeTrongNgay();
    }
}