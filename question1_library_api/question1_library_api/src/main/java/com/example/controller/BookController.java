package com.example.controller;

import com.example.model.Book;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    List<Book> books = new ArrayList<>(Arrays.asList(
            new Book(1L,"Clean Code","Robert Martin","978-0132350884",2008),
            new Book(2L,"Effective Java","Joshua Bloch","978-0134685991",2018),
            new Book(3L,"Java Basics","John Doe","123456789",2020)
    ));

    // GET ALL
    @GetMapping
    public List<Book> getAllBooks() {
        return books;
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id){
        return books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // SEARCH BY TITLE
    @GetMapping("/search")
    public List<Book> search(@RequestParam String title){
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(title.toLowerCase()))
                .toList();
    }

    // ADD BOOK
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book){
        book.setId((long)(books.size()+1));
        books.add(book);
        return ResponseEntity.status(201).body(book);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        boolean removed = books.removeIf(b -> b.getId().equals(id));
        return removed ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}