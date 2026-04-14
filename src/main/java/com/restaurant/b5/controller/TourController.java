package com.restaurant.b5.controller;

import com.restaurant.b5.model.dto.TourDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/tours")
public class TourController {

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        if (!model.containsAttribute("tourDto")) {
            model.addAttribute("tourDto", new TourDto());
        }
        return "create-tour";
    }

    @PostMapping("/create")
    public String createTour(@Valid @ModelAttribute("tourDto") TourDto tourDto,
                             BindingResult bindingResult,
                             RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "create-tour";
        }

        redirectAttributes.addFlashAttribute("successMessage", "Tạo tour thành công: " + tourDto.getTourCode());
        return "redirect:/tours/create";
    }
}

