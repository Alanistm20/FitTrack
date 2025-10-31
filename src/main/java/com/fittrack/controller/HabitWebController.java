package com.fittrack.controller;


import com.fittrack.entity.*;
import com.fittrack.service.HabitService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.*;


@Controller
@RequestMapping("/habits")
public class HabitWebController {
    private final HabitService service;
    public HabitWebController(HabitService s){ this.service = s; }


    private UUID currentUserId(Authentication auth){
// Demo: mapear por email → UUID fijo según data.sql
        String email = auth.getName();
        if(email.equals("admin@fittrack.com")) return UUID.fromString("11111111-1111-1111-1111-111111111111");
        return UUID.fromString("22222222-2222-2222-2222-222222222222");
    }


    @GetMapping
    public String list(Model model, Authentication auth){
        model.addAttribute("items", service.listByUser(currentUserId(auth)));
        model.addAttribute("types", HabitType.values());
        model.addAttribute("form", new Habit());
        return "habits/list";
    }


    @PostMapping
    public String create(@ModelAttribute("form") @Valid Habit form, BindingResult br,
                         Authentication auth, RedirectAttributes ra){
        if(br.hasErrors()) return "habits/list";
        service.save(currentUserId(auth), form);
        ra.addFlashAttribute("ok","Hábito guardado");
        return "redirect:/habits";
    }


    @PostMapping("/{id}/delete")
    public String delete(@PathVariable UUID id, RedirectAttributes ra){
        service.delete(id);
        ra.addFlashAttribute("ok","Hábito eliminado");
        return "redirect:/habits";
    }
}