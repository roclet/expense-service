package za.co.kmc.expensetracker.controller;

import za.co.kmc.expensetracker.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final PeriodService periodService;

    public DashboardController(PeriodService periodService) {
        this.periodService = periodService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("periods",
                periodService.findAll());

        return "dashboard";
    }
}