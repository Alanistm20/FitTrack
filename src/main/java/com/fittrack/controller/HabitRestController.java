package com.fittrack.controller;

import com.fittrack.entity.Habit;
import com.fittrack.entity.User;
import com.fittrack.service.HabitService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/habits")
@CrossOrigin(origins = "*") // Permite acceso desde Android (10.0.2.2)
public class HabitRestController {

    private final HabitService service;

    public HabitRestController(HabitService service) {
        this.service = service;
    }

    // 🔹 Obtener el ID de usuario autenticado (modo demo)
    private UUID currentUserId(Authentication auth) {
        String email = auth.getName();
        if (email.equals("admin@fittrack.com")) {
            return UUID.fromString("11111111-1111-1111-1111-111111111111");
        }
        return UUID.fromString("22222222-2222-2222-2222-222222222222");
    }

    //  Listar hábitos desde la app Android
    @GetMapping("/android")
    public List<Habit> listForAndroid(Authentication auth) {
        return service.listByUser(currentUserId(auth));
    }

    //  Crear nuevo hábito
    @PostMapping
    public Habit create(@RequestBody Habit habit, Authentication auth) {
        UUID userId = currentUserId(auth);
        User user = new User();
        user.setId(userId);
        habit.setUser(user);
        return service.save(userId, habit);
    }

    // Actualizar hábito existente
    @PutMapping("/{id}")
    public Habit update(@PathVariable UUID id, @RequestBody Habit habit, Authentication auth) {
        UUID userId = currentUserId(auth);
        User user = new User();
        user.setId(userId);
        habit.setUser(user);
        habit.setId(id);
        return service.save(userId, habit);
    }

    //  Eliminar un hábito
    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}
