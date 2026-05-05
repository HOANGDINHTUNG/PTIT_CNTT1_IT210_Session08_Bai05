package com.re.bai05.controller;

import com.re.bai05.dto.TourDto;
import com.re.bai05.service.TourService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/tours")
public class TourController {

    private final TourService tourService;

    public TourController(TourService tourService) {
        this.tourService = tourService;
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {

        if (!model.containsAttribute("tour")) {
            model.addAttribute("tour", new TourDto());
        }

        return "create-tour";
    }

    @PostMapping("/create")
    public String createTour(
            @Valid @ModelAttribute("tour") TourDto tourDto,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes
    ) {

        /*
         * BindingResult bắt buộc phải đứng ngay sau @Valid @ModelAttribute.
         * Nếu đặt sai vị trí, Spring có thể ném lỗi 400 thay vì quay lại form.
         */
        if (bindingResult.hasErrors()) {
            return "create-tour";
        }

        tourService.createTour(tourDto);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Tạo tour du lịch thành công!"
        );

        return "redirect:/tours/create";
    }
}
