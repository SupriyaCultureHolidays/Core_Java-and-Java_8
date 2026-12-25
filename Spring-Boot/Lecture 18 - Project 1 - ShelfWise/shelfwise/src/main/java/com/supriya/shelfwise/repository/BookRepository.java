package com.supriya.shelfwise.repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

import com.supriya.shelfwise.model.Book;

// No database yet, so this Map does the job that JpaRepository did in Lecture 17.
@Repository
public class BookRepository {

    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    public Book save(Book book) {
        // No id yet means a new book, so generate one.
        if (book.getId() == null) {
            book.setId(idGenerator.incrementAndGet());
        }
        books.put(book.getId(), book);
        return book;
    }

    public boolean existsByIsbn(String isbn) {
        for (Book book : books.values()) {
            if (book.getIsbn().equals(isbn)) {
                return true;
            }
        }
        return false;
    }
}
