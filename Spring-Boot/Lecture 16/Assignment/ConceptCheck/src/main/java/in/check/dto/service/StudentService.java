package in.check.dto.service;

import in.check.dto.dto.CreateStudentRequestDto;
import in.check.dto.dto.StudentResponseDto;
import in.check.dto.entity.Student;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    // DB-র বদলে memory-র Map; nextId = auto increment-এর মতো
    private final Map<Long, Student> store = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public StudentResponseDto createStudent(CreateStudentRequestDto requestDto) {
        System.out.println("service: createStudent called");

        Student student = mapToEntity(requestDto);
        student.setId(nextId.getAndIncrement());
        store.put(student.getId(), student);

        System.out.println("saved: " + student);
        return mapToDto(student);
    }

    public StudentResponseDto getStudent(Long id) {
        Student student = store.get(id);
        return student == null ? null : mapToDto(student);
    }

    public List<StudentResponseDto> getAllStudents() {
        return store.values().stream()
                .map(this::mapToDto)
                .toList();
    }

    // Request DTO -> Entity
    private Student mapToEntity(CreateStudentRequestDto requestDto) {
        Student student = new Student();
        // TODO ৪
        student.setName(requestDto.getName());
        student.setAge(requestDto.getAge());
        student.setEmail(requestDto.getEmail());
        student.setRole("STUDENT");
        student.setCreatedAt(LocalDateTime.now());
        student.setDeleted(false);

        return student;
    }

    // Entity -> Response DTO
    private StudentResponseDto mapToDto(Student student) {
        StudentResponseDto responseDto = new StudentResponseDto();
        // TODO ৫
        responseDto.setName(student.getName());
        responseDto.setEmail(student.getEmail());
        responseDto.setAge(student.getAge());
        responseDto.setId(student.getId());
        responseDto.setMessage("This is created");

        return responseDto;
    }
}
