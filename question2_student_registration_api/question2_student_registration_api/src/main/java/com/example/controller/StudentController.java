package com.example.controller;

import com.example.model.Student;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    List<Student> students = new ArrayList<>(Arrays.asList(
            new Student(1L,"John","Doe","john@mail.com","Computer Science",3.7),
            new Student(2L,"Jane","Smith","jane@mail.com","IT",3.2),
            new Student(3L,"Mike","Brown","mike@mail.com","Computer Science",3.9),
            new Student(4L,"Anna","White","anna@mail.com","Business",3.4),
            new Student(5L,"Chris","Green","chris@mail.com","Computer Science",3.6)
    ));

    @GetMapping
    public List<Student> getAll(){
        return students;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable Long id){
        return students.stream()
                .filter(s->s.getStudentId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/major/{major}")
    public List<Student> byMajor(@PathVariable String major){
        return students.stream()
                .filter(s->s.getMajor().equalsIgnoreCase(major))
                .toList();
    }

    @GetMapping("/filter")
    public List<Student> filterGpa(@RequestParam Double gpa){
        return students.stream()
                .filter(s->s.getGpa()>=gpa)
                .toList();
    }

    @PostMapping
    public ResponseEntity<Student> add(@RequestBody Student s){
        s.setStudentId((long)(students.size()+1));
        students.add(s);
        return ResponseEntity.status(201).body(s);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable Long id,
                                          @RequestBody Student updated){
        for(Student s:students){
            if(s.getStudentId().equals(id)){
                s.setFirstName(updated.getFirstName());
                s.setLastName(updated.getLastName());
                s.setEmail(updated.getEmail());
                s.setMajor(updated.getMajor());
                s.setGpa(updated.getGpa());
                return ResponseEntity.ok(s);
            }
        }
        return ResponseEntity.notFound().build();
    }
}