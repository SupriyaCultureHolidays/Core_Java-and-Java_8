package com.supriya.shelfwise.service;

import org.springframework.stereotype.Service;

import com.supriya.shelfwise.repository.BookRepository;

@Service
public class BookService {
    private  BookRepository bookRepository;

    public BookService(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    
}
