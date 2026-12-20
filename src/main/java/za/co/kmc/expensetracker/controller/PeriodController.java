package za.co.kmc.expensetracker.controller;

import za.co.kmc.expensetracker.entity.ExpensePeriod;
import za.co.kmc.expensetracker.service.PeriodService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/periods")
public class PeriodController {

    private final PeriodService service;

    public PeriodController(PeriodService service) {
        this.service = service;
    }

    @GetMapping
    public String periods(Model model) {
        model.addAttribute("periods", service.findAll());
        model.addAttribute("period", new ExpensePeriod());
        return "periods";
    }

    @PostMapping("/save")
    public String save(
            @ModelAttribute("period") ExpensePeriod period) {
        service.save(period);
        return "redirect:/periods";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/periods";
    }
}