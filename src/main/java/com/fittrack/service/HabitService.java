package  com.fittrack.service;


import com.fittrack.entity.*;
import com.fittrack.repo.*;
import org.springframework.stereotype.Service;
import java.util.*;


@Service
public class HabitService {
    private final HabitRepository habitRepository;
    private final UserRepository userRepository;
    public HabitService(HabitRepository hr, UserRepository ur){ this.habitRepository = hr; this.userRepository = ur; }


    public List<Habit> listByUser(UUID userId){ return habitRepository.findByUserIdOrderByNameAsc(userId); }
    public Habit save(UUID userId, Habit h){
        User u = userRepository.findById(userId).orElseThrow();
        if(h.getId()==null) h.setId(UUID.randomUUID());
        h.setUser(u);
        return habitRepository.save(h);
    }
    public Optional<Habit> find(UUID id){ return habitRepository.findById(id); }
    public void delete(UUID id){ habitRepository.deleteById(id); }
}