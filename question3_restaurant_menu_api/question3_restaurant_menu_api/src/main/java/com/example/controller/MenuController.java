package com.example.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.MenuItem; // Fixed: was "Menutem" (wrong capital)

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    List<MenuItem> menu = new ArrayList<>(Arrays.asList(
        new MenuItem(1L, "Burger", "Beef burger", 8.5, "Main Course", true),
        new MenuItem(2L, "Pizza", "Cheese pizza", 10.0, "Main Course", true),
        new MenuItem(3L, "Cake", "Chocolate cake", 4.0, "Dessert", true),
        new MenuItem(4L, "Coffee", "Hot coffee", 2.5, "Beverage", true)
    ));

    // GET ALL
    @GetMapping
    public List<MenuItem> getAllMenuItems() {
        return menu;
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getMenuItemById(@PathVariable Long id) {
        return menu.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET BY CATEGORY
    @GetMapping("/category")
    public List<MenuItem> getByCategory(@RequestParam String category) {
        List<MenuItem> result = new ArrayList<>();
        for (MenuItem item : menu) {
            if (item.getCategory().equalsIgnoreCase(category)) {
                result.add(item);
            }
        }
        return result;
    }

    // POST
    @PostMapping
    public MenuItem addMenuItem(@RequestBody MenuItem item) {
        menu.add(item);
        return item;
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<MenuItem> updateMenuItem(@PathVariable Long id,
                                                    @RequestBody MenuItem updated) {
        for (int i = 0; i < menu.size(); i++) {
            if (menu.get(i).getId().equals(id)) {
                updated.setId(id);
                menu.set(i, updated);
                return ResponseEntity.ok(updated);
            }
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenuItem(@PathVariable Long id) {
        boolean removed = menu.removeIf(item -> item.getId().equals(id));
        return removed ? ResponseEntity.ok().build()
                       : ResponseEntity.notFound().build();
    }
}