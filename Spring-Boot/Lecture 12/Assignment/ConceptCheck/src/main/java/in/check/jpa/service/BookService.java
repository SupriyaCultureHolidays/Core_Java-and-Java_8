package in.check.jpa.service;

import in.check.jpa.entity.Book;
import in.check.jpa.repository.BookRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book createBook(Book book) {
        // TODO ৫: DB-তে save করে ফেরত দাও
        return null;
    }

    public Book getBook(Long id) {
        // TODO ৫: id দিয়ে খোঁজো (কী type ফেরত আসে?) — না পেলে null
        return null;
    }

    public List<Book> getAllBooks() {
        // TODO ৫: সব book
        return List.of();
    }

    public Book updateBook(Long id, Book req) {
        // TODO ৬: id দিয়ে খোঁজো — না পেলে null।
        //         পেলে সেই book-এ req-এর title, author, price বসাও, তারপর save করে ফেরত দাও
        return null;
    }

    public boolean deleteBook(Long id) {
        // TODO ৬: এই id আছে কি না দেখো — না থাকলে false; থাকলে delete করে true
        return false;
    }
}
