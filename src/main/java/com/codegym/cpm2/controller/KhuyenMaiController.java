package com.codegym.cpm2.controller;

import com.codegym.cpm2.model.KhuyenMai;
import com.codegym.cpm2.service.IKhuyenMaiService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/khuyenmai")
public class KhuyenMaiController {
    @Autowired
    private IKhuyenMaiService khuyenMaiService;

    @GetMapping("")
    public String list(@RequestParam(value = "mucGiamGia", required = false) Double mucGiamGia,
                       @RequestParam(value = "batDau", required = false) @DateTimeFormat(pattern = "dd/MM/yyyy") LocalDate batDau,
                       @RequestParam(value = "ketThuc", required = false) @DateTimeFormat(pattern = "dd/MM/yyyy") LocalDate ketThuc,
                       Model model) {
        List<KhuyenMai> khuyenMais;
        if (mucGiamGia != null || batDau != null || ketThuc != null) {
            khuyenMais = khuyenMaiService.search(mucGiamGia, batDau, ketThuc);
        } else {
            khuyenMais = khuyenMaiService.findAll();
        }
        model.addAttribute("khuyenMais", khuyenMais);
        return "khuyenmai/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("khuyenMai", new KhuyenMai());
        return "khuyenmai/create";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("khuyenMai") KhuyenMai khuyenMai, BindingResult bindingResult, RedirectAttributes redirectAttributes) {
        if (khuyenMai.getThoiGianBatDau() != null && khuyenMai.getThoiGianBatDau().isBefore(LocalDate.now())) {
            bindingResult.rejectValue("thoiGianBatDau", "error.thoiGianBatDau", "Thời gian bắt đầu phải lớn hơn thời gian hiện tại.");
        }
        if (khuyenMai.getThoiGianBatDau() != null && khuyenMai.getThoiGianKetThuc() != null) {
            if (!khuyenMai.getThoiGianKetThuc().isAfter(khuyenMai.getThoiGianBatDau())) {
                bindingResult.rejectValue("thoiGianKetThuc", "error.thoiGianKetThuc", "Thời gian kết thúc phải lớn hơn thời gian bắt đầu ít nhất 1 ngày.");
            }
        }

        if (bindingResult.hasErrors()) {
            return "khuyenmai/create";
        }
        khuyenMaiService.save(khuyenMai);
        redirectAttributes.addFlashAttribute("message", "Thêm mới khuyến mãi thành công!");
        return "redirect:/khuyenmai";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<KhuyenMai> khuyenMai = khuyenMaiService.findById(id);
        if (khuyenMai.isPresent()) {
            model.addAttribute("khuyenMai", khuyenMai.get());
            return "khuyenmai/create";
        }
        return "redirect:/khuyenmai";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam("id") Long id, RedirectAttributes redirectAttributes) {
        khuyenMaiService.remove(id);
        redirectAttributes.addFlashAttribute("message", "Xóa khuyến mãi thành công!");
        return "redirect:/khuyenmai";
    }
}
