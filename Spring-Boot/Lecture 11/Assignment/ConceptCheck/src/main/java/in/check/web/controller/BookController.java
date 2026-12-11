package in.check.web.controller;

import in.check.web.model.Book;
import in.check.web.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// TODO ৫: JSON ফেরত দেওয়া controller, আর সব URL শুরু হবে "/api/books" দিয়ে
public class BookController {

    // TODO ৬: BookService field + constructor injection

    // TODO ৭: POST /api/books/create-এর handler; book আসবে request-এর JSON body থেকে
    public ResponseEntity<Book> createBook(Book book) {
        System.out.println("Controller: request in, title = " + book.getTitle());
        Book created = null;   // TODO ৬: service দিয়ে save করো
        System.out.println("Controller: response out");
        return null;           // TODO ৭: status 201 (CREATED) + body = created
    }
}
