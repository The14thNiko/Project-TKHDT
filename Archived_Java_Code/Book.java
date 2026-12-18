public class Book {
    private final String id;
    private String title;
    private String author;
    private String publisher;
    private String categoryId;
    private int quantity;

    public Book(String id, String title, String author, String publisher, String categoryId, int quantity) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.categoryId = categoryId;
        this.quantity = quantity;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getPublisher() { return publisher; }
    public String getCategoryId() { return categoryId; }
    public int getQuantity() { return quantity; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    public void setCategoryId(String categoryId) { this.categoryId = categoryId; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}