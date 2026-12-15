package in.check.errors;

import in.check.errors.StudentService.Student;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    // Request DTO — নিয়মগুলো লেখা আছে (Lecture 16)
    public record CreateStudentRequest(
            @NotBlank(message = "Name cannot be blank") String name,
            @NotNull(message = "Age is required") @Min(value = 18, message = "Student must be at least 18 years old") Integer age,
            @NotBlank(message = "Email cannot be blank") @Email(message = "Email must be valid") String email) {}

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // খেয়াল করো: কোনো if, null check বা 404 logic নেই — শুধু success path
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudent(id));
    }

    @PostMapping
    public ResponseEntity<Student> create(/* TODO ৮ */ @RequestBody CreateStudentRequest req) {
        Student saved = studentService.create(req.name(), req.age(), req.email());
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
