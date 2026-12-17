import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class BookCart {
    private final List<Book> items = new ArrayList<>();

    public void addItem(Book book) {
        items.add(Objects.requireNonNull(book));
    }

    public boolean removeItem(Book book) {
        return items.remove(book);
    }

    public List<Book> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void clearCart() {
        items.clear();
    }
}