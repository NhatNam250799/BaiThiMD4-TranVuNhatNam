package com.baithimd4.controller;

import com.baithimd4.model.Promotion;
import com.baithimd4.sevice.PromotionService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/promotions")
public class PromotionController {
    private final PromotionService service;

    public PromotionController(PromotionService service) {
        this.service = service;
    }
    @GetMapping("/form")
    public String showGreeting(){
        return "/form";
    }
    @GetMapping
    public String list(@RequestParam(value = "q", required = false) Long q, Model model) {
        List<Promotion> promos = (q != null) ? service.searchByDiscount(q) : service.getAll();
        model.addAttribute("promotions", promos);
        model.addAttribute("searchValue", q);
        return "promotions/list";
    }
    @GetMapping("/create")
    public String createForm(Model model) {
        if(!model.containsAttribute("promotion")) {
            model.addAttribute("promotion", new Promotion());
        }
        return "promotions/form";
    }
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("promotion") Promotion promotion,
                       BindingResult br,
                       RedirectAttributes ra) {
        if(br.hasErrors()) {
            ra.addFlashAttribute("org.springframework.validation.BindingResult.promotion", br);
            ra.addFlashAttribute("promotion", promotion);
            return "redirect:/promotions/create";
        }
        service.save(promotion);
        ra.addFlashAttribute("successMessage", "Đã thêm/cập nhật khuyến mãi thành công");
        return "redirect:/promotions";
    }
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model, RedirectAttributes ra) {
        return service.findById(id).map(p -> {
            model.addAttribute("promotion", p);
            return "promotions/form";
        }).orElseGet(() -> {
            ra.addFlashAttribute("errorMessage", "Không tìm thấy khuyến mãi.");
            return "redirect:/promotions";
        });
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        service.deleteById(id);
        ra.addFlashAttribute("successMessage", "Đã xóa khuyến mãi.");
        return "redirect:/promotions";
    }
}
