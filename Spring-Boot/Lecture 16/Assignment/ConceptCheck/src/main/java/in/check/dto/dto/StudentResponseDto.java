package in.check.dto.dto;

// API client-কে যা ফেরত দেবে — শুধু এগুলোই। role/deleted/createdAt নেই।
public class StudentResponseDto {

    private Long id;
    private String name;
    private String email;
    private Integer age;
    private String message;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
