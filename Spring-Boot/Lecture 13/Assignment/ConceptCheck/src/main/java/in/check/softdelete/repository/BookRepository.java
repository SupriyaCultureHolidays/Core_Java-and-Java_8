package in.check.softdelete.repository;

import in.check.softdelete.entity.Book;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {

    // TODO ৪: যেসব book মোছা হয়নি (deleted = false) — List

    // TODO ৪: id মেলে AND মোছা হয়নি — Optional
}
