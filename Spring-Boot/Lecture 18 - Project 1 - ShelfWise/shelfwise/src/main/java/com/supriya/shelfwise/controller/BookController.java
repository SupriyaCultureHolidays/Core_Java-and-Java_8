package com.supriya.shelfwise.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.supriya.shelfwise.dto.request.CreateBookRequest;
import com.supriya.shelfwise.dto.response.BookResponse;
import com.supriya.shelfwise.service.BookService;

@RestController
@RequestMapping("/books")
public class BookController {
    private BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<BookResponse> createBook(@RequestBody CreateBookRequest createBookRequest) {

        // return ResponseEntity.status(HttpStatus.CREATED).body(createBookRequest);
        return bookService
    }
}
