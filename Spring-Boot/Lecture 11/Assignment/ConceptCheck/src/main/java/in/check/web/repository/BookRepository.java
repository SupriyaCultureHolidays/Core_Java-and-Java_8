package in.check.web.repository;

import in.check.web.model.Book;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;

// TODO ৩: data-র স্তরের Spring Bean বানাও
@Repository
public class BookRepository {

    // DB-র বদলে একটা Map (রেডি)
    private final Map<Long, Book> store = new HashMap<>();
    private long nextId = 1;

    public Book save(Book book) {
        System.out.println("  -> Repository: saving");
        book.setId(nextId++);
        store.put(book.getId(), book);
        return book;
    }
}
