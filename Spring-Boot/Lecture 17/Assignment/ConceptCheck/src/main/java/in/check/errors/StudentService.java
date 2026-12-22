package in.check.errors;

import in.check.errors.exception.StudentNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {

    public record Student(Long id, String name, Integer age, String email) {
    }

    // DB-র বদলে একটা Map — অ্যাপ বন্ধ হলে data মুছে যায়
    private final Map<Long, Student> store = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public StudentService() {
        create("Riya", 21, "riya@gmail.com"); // id 1 আগে থেকেই আছে
    }

    public Student getStudent(Long id) {
        // TODO ৩
        return Optional.ofNullable(store.get(id))
                .orElseThrow(() -> new StudentNotFoundException("Student with id " + id + " not found"));
        // return store.get(id); // placeholder — TODO ৩ লেখার পরে এই লাইন মুছে দাও (না
        // পেলে null ফেরত দেয়!)
    }

    public Student create(String name, Integer age, String email) {
        Student s = new Student(nextId.getAndIncrement(), name, age, email);
        store.put(s.id(), s);
        return s;
    }
}
