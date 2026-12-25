package com.supriya.shelfwise.mapper;

import org.springframework.stereotype.Component;

import com.supriya.shelfwise.dto.BookResponse;
import com.supriya.shelfwise.dto.CreateBookRequest;
import com.supriya.shelfwise.model.Book;

@Component
public class BookMapper {

    public Book mapToModel(CreateBookRequest request) {
        Book book = new Book();

        book.setIsbn(request.getIsbn());
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setCategory(request.getCategory());
        book.setTotalCopies(request.getTotalCopies());
        book.setAvailableCopies(request.getTotalCopies()); // new book: nothing is borrowed yet

        return book;
    }

    public BookResponse mapToDto(Book book) {
        BookResponse response = new BookResponse();

        response.setId(book.getId());
        response.setIsbn(book.getIsbn());
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        response.setCategory(book.getCategory());
        response.setTotalCopies(book.getTotalCopies());
        response.setAvailableCopies(book.getAvailableCopies());

        return response;
    }
}
