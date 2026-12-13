package in.check.jpa.service;

import in.check.jpa.entity.Book;
import in.check.jpa.repository.BookRepository;

import java.util.ArrayList;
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
        return bookRepository.save(book);
    }

    public Book getBook(Long id) {
        // TODO ৫: id দিয়ে খোঁজো (কী type ফেরত আসে?) — না পেলে null
        Optional<Book> getBookRes = bookRepository.findById(id);
        if (getBookRes.isPresent()) {
            return getBookRes.get();
        }
        return null;
    }

    public List<Book> getAllBooks() {
        // TODO ৫: সব book
        List<Book> allBooks = bookRepository.findAll();
        return allBooks;
    }

    public Book updateBook(Long id, Book req) {
        // TODO ৬: id দিয়ে খোঁজো — না পেলে null।
        // পেলে সেই book-এ req-এর title, author, price বসাও, তারপর save করে ফেরত দাও
        Optional<Book> getBookRes = bookRepository.findById(id);
        if (getBookRes.isEmpty()) {
            return null;
        }
        Book exitBook = getBookRes.get();
        exitBook.setTitle(req.getTitle());
        exitBook.setAuthor(req.getAuthor());
        exitBook.setPrice(req.getPrice());

        return bookRepository.save(exitBook);

    }

    public boolean deleteBook(Long id) {
        // TODO ৬: এই id আছে কি না দেখো — না থাকলে false; থাকলে delete করে true

        if (!bookRepository.existsById(id)) {
            return false;
        }
        bookRepository.deleteById(id);
        return true;
    }
}
