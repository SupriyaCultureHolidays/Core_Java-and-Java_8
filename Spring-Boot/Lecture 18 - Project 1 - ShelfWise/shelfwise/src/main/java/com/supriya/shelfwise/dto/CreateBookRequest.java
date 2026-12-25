package com.supriya.shelfwise.dto;

import com.supriya.shelfwise.model.Book.Category;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// Only what the client is allowed to send. id and availableCopies are set by the server.
public class CreateBookRequest {

    @NotBlank
    @Pattern(regexp = "\\d{10}|\\d{13}", message = "must be 10 or 13 digits")
    private String isbn;

    @NotBlank
    @Size(max = 200)
    private String title;

    @NotBlank
    @Size(max = 200)
    private String author;

    @NotNull
    private Category category;

    @Min(1)
    @Max(1000)
    private int totalCopies;

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public Category getCategory() {
        return category;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }
}
