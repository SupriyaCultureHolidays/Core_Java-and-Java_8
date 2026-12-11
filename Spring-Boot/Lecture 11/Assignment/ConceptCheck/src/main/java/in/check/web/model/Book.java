package in.check.web.model;

// রেডি — শুধু ধাপ ৪-এ getPrice() comment করবে।
// এটা Spring Bean না: প্রতিটা request-এ নতুন Book আসে, তাই কোনো annotation নেই।
public class Book {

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
