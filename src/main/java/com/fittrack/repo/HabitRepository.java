package com.fittrack.repo;


import com.fittrack.entity.Habit;
import com.fittrack.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;


public interface HabitRepository extends JpaRepository<Habit, UUID> {
    List<Habit> findByUserIdOrderByNameAsc(UUID userId);
}