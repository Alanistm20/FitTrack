package com.fittrack.controller;

import com.fittrack.entity.Habit;
import com.fittrack.service.HabitService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/habits")
@CrossOrigin(origins = "*")
public class HabitApiController {

    private final HabitService habitService;

    public HabitApiController(HabitService habitService) {
        this.habitService = habitService;
    }

    // 🔹 Endpoint para listar hábitos desde el panel web
    @GetMapping("/web")
    public List<Habit> listForWeb() {
        UUID userId = getCurrentUserIdOrDemo();
        System.out.println("Mostrando hábitos del usuario WEB: " + userId);
        return habitService.listByUser(userId);
    }

    private UUID getCurrentUserIdOrDemo() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getName())) {
            try {
                return UUID.fromString(auth.getName());
            } catch (IllegalArgumentException e) {
                return UUID.nameUUIDFromBytes(auth.getName().getBytes());
            }
        } else {
            return UUID.nameUUIDFromBytes("demo_user".getBytes());
        }
    }
}
