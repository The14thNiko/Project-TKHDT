import java.time.LocalDateTime;

public class Notification {
    private final String id;
    private final String title;
    private final String content;
    private final LocalDateTime createdAt;

    public Notification(String id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}