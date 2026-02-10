package com.example.controller;

import com.example.model.Task;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    List<Task> tasks=new ArrayList<>(Arrays.asList(
            new Task(1L,"Study","Read Spring Boot",false,"HIGH","2026-02-20"),
            new Task(2L,"Workout","Gym",true,"MEDIUM","2026-02-12"),
            new Task(3L,"Shopping","Buy food",false,"LOW","2026-02-15")
    ));

    @GetMapping
    public List<Task> all(){ return tasks; }

    @GetMapping("/{id}")
    public ResponseEntity<Task> byId(@PathVariable Long id){
        return tasks.stream().filter(t->t.getTaskId().equals(id))
                .findFirst().map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/status")
    public List<Task> status(@RequestParam boolean completed){
        return tasks.stream()
                .filter(t->t.isCompleted()==completed).toList();
    }

    @GetMapping("/priority/{p}")
    public List<Task> priority(@PathVariable String p){
        return tasks.stream()
                .filter(t->t.getPriority().equalsIgnoreCase(p)).toList();
    }

    @PostMapping
    public ResponseEntity<Task> add(@RequestBody Task t){
        t.setTaskId((long)(tasks.size()+1));
        tasks.add(t);
        return ResponseEntity.status(201).body(t);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> update(@PathVariable Long id,@RequestBody Task u){
        for(Task t:tasks){
            if(t.getTaskId().equals(id)){
                t.setTitle(u.getTitle());
                t.setDescription(u.getDescription());
                t.setPriority(u.getPriority());
                t.setDueDate(u.getDueDate());
                t.setCompleted(u.isCompleted());
                return ResponseEntity.ok(t);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<Task> complete(@PathVariable Long id){
        for(Task t:tasks){
            if(t.getTaskId().equals(id)){
                t.setCompleted(true);
                return ResponseEntity.ok(t);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        boolean removed=tasks.removeIf(t->t.getTaskId().equals(id));
        return removed?ResponseEntity.noContent().build():
                ResponseEntity.notFound().build();
    }
}