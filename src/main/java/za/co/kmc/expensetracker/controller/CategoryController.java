package za.co.kmc.expensetracker.controller;

import za.co.kmc.expensetracker.entity.ExpenseCategory;
import za.co.kmc.expensetracker.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }

    @GetMapping
    public String categories(Model model) {
        model.addAttribute("categories", service.findAll());
        model.addAttribute("category", new ExpenseCategory());
        return "categories";
    }

    @PostMapping("/save")
    public String save(
            @ModelAttribute ExpenseCategory category) {
        service.save(category);
        return "redirect:/categories";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/categories";
    }
}