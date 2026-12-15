package in.check.dto.entity;

import java.time.LocalDateTime;

// "ভেতরের জগৎ" — লেকচারে এটা @Entity (DB table)। এখানে DB নেই, তাই সাধারণ class।
// id, role, deleted, createdAt — এগুলো server ঠিক করবে, client না।
public class Student {

    private Long id;
    private String name;
    private String email;
    private Integer age;
    private String role;
    private Boolean deleted;
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public Boolean getDeleted() { return deleted; }
    public void setDeleted(Boolean deleted) { this.deleted = deleted; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', email='" + email + "', age=" + age
                + ", role=" + role + ", deleted=" + deleted + "}";
    }
}
