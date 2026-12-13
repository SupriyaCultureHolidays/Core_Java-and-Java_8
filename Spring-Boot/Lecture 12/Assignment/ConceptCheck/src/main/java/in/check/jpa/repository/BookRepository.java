package in.check.jpa.repository;

import in.check.jpa.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

// TODO ৪: কোনো method লিখবে না — শুধু ঠিক interface extend করো (কোন entity, id-র type কী?)
public interface BookRepository  extends JpaRepository<Book, Long> {
}
