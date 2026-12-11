package in.check.web.service;

import in.check.web.model.Book;
import in.check.web.repository.BookRepository;
import org.springframework.stereotype.Service;

// TODO ৪: business স্তরের Spring Bean বানাও
public class BookService {

    // TODO ৪: BookRepository field + constructor injection

    public Book createBook(Book book) {
        System.out.println(" -> Service: in");
        Book saved = null;   // TODO ৪: repository দিয়ে save করো
        System.out.println(" <- Service: out");
        return saved;
    }
}
