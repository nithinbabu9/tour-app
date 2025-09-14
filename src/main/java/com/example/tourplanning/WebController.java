package com.example.tourplanning;


import com.example.tourplanning.Tour;
import com.example.tourplanning.TourService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {
    private final TourService service;

    public WebController(TourService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("tours", service.listAll());
        model.addAttribute("tour", new Tour());
        return "index";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Tour tour) {
        service.save(tour);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        var maybe = service.getById(id);
        if (maybe.isEmpty()) {
            return "redirect:/";
        }
        model.addAttribute("tour", maybe.get());
        return "edit";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Tour tour) {
        service.save(tour);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/";
    }
}
