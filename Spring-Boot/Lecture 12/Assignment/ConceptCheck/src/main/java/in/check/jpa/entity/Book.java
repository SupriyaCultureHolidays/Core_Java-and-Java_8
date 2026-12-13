package in.check.jpa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

// TODO ৩: এই ক্লাস DB-র একটা table হবে
@Entity
public class Book {

    // TODO ৩: primary key
    @Id
    private Long id;
    private String title;
    private String author;
    private int price;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }
}
