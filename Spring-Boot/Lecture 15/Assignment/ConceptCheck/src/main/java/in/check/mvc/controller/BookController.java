package in.check.mvc.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// TODO ২ — REST controller, সব endpoint "/books" দিয়ে শুরু
@RestController
@RequestMapping("/books")
public class BookController {

    // ছোট রাখার জন্য service/repository নেই — Map-ই "DB"
    private final Map<Long, Book> books = new LinkedHashMap<>();

    public BookController() {
        System.out.println("[bean] BookController created");
    }

    // TODO ৩ — POST /books ; JSON body থেকে Book বানাও
    @PostMapping
    public ResponseEntity<Book> create(@RequestBody Book book) {
        books.put(book.getId(), book);
        return ResponseEntity.status(201).body(book);
    }

    // TODO ৪ — GET /books/1 ; URL-এর {id} অংশটা id-তে বসাও (নাম লিখে দিও)
    @GetMapping("/{id}")
    public ResponseEntity<Book> getOne(@PathVariable("id") Long id) {
        Book book = books.get(id);
        if (book == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(book);
    }

    // TODO ৫ — GET /books?author=fowler ; query থেকে author (নাম লিখে দিও)
    @GetMapping("")
    public List<Book> getAll(@RequestParam("author") String author) {
        List<Book> result = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.getAuthor().equalsIgnoreCase(author)) result.add(b);
        }
        return result;
    }

    public static class Book {
        private Long id;
        private String title;
        private String author;

        public Book() { }   // Jackson JSON থেকে object বানাতে এটা লাগে

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getAuthor() { return author; }
        public void setAuthor(String author) { this.author = author; }
    }
}
