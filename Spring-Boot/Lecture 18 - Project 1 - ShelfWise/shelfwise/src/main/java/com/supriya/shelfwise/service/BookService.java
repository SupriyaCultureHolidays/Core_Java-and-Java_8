package com.supriya.shelfwise.service;

import org.springframework.stereotype.Service;

import com.supriya.shelfwise.dto.BookResponse;
import com.supriya.shelfwise.dto.CreateBookRequest;
import com.supriya.shelfwise.mapper.BookMapper;
import com.supriya.shelfwise.model.Book;
import com.supriya.shelfwise.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public BookService(BookRepository bookRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
    }

    // synchronized: two requests with the same ISBN must not pass the check together.
    public synchronized BookResponse createBook(CreateBookRequest request) {
        // TODO Phase 4: throw DuplicateResourceException (409), like Lecture 17
        if (bookRepository.existsByIsbn(request.getIsbn())) {
            throw new IllegalStateException("Book with ISBN " + request.getIsbn() + " already exists");
        }

        Book book = bookMapper.mapToModel(request);
        Book savedBook = bookRepository.save(book);

        return bookMapper.mapToDto(savedBook);
    }
}
