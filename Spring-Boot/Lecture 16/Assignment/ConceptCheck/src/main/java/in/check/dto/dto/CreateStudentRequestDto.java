package in.check.dto.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// Client শুধু এই তিনটে field পাঠাতে পারবে — এটাই API contract।
public class CreateStudentRequestDto {

    // TODO ৩: ফাঁকা/শুধু space নয় + ২ থেকে ৫০ অক্ষর
    @NotBlank(message = "Name is required")
    @Size(max = 50, min = 2, message = "name should be under 2 to 50 char")
    private String name;

    // TODO ৩: ফাঁকা নয় + সঠিক email format
    @NotBlank(message = "Email is required")
    @Email(message = "Please enter vaild email")
    private String email;

    // TODO ৩: দিতেই হবে + কমপক্ষে ১৮
    @NotNull(message = "given age")
    @Min(value = 18, message = "age should be 18")
    private Integer age;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
}
