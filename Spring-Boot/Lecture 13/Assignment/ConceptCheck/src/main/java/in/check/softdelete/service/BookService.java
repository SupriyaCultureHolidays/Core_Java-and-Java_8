package in.check.softdelete.service;

import in.check.softdelete.entity.Book;
import in.check.softdelete.repository.BookRepository;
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
        // TODO ৫: client যা-ই পাঠাক, নতুন book সবসময় "মোছা হয়নি"
        return bookRepository.save(book);
    }

    public Book getBook(Long id) {
        Optional<Book> found = bookRepository.findById(id);   // TODO ৫: মোছা book যেন না আসে
        return found.orElse(null);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();                      // TODO ৫: মোছা book যেন না আসে
    }

    public Book updateBook(Long id, Book req) {
        Optional<Book> existing = bookRepository.findById(id); // TODO ৫: মোছা book update হবে না
        if (existing.isEmpty()) {
            return null;
        }
        Book book = existing.get();
        book.setTitle(req.getTitle());
        book.setAuthor(req.getAuthor());
        book.setPrice(req.getPrice());
        return bookRepository.save(book);
    }

    // hard delete — row সত্যিই মুছে যায় (Lecture 12)
    public boolean deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            return false;
        }
        bookRepository.deleteById(id);
        return true;
    }

    // soft delete — row থাকে, শুধু deleted = true
    public boolean softDeleteBook(Long id) {
        // TODO ৬: মোছা-হয়নি এমন book খোঁজো — না পেলে false;
        //         পেলে deleted = true বসিয়ে save করো, true ফেরত দাও
        return false;
    }
}
