package com.krishi.intelligence.controller;

import com.krishi.intelligence.service.FarmRecordService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    private final FarmRecordService service;
    public DashboardController(FarmRecordService service) { this.service = service; }
    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("records", service.recent());
        model.addAttribute("summary", service.summary());
        return "index";
    }
}
