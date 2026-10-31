import java.util.ArrayList;
import java.util.List;

public class BookService {
    public List<Book> search(String keyword) {
        List<Book> result = new ArrayList<>();
        String lower = keyword.toLowerCase();
        for (Book book : DataStore.BOOKS) {
            if (book.getTitle().toLowerCase().contains(lower)
                    || book.getAuthor().toLowerCase().contains(lower)
                    || book.getPublisher().toLowerCase().contains(lower)) {
                result.add(book);
            }
        }
        return result;
    }

    public Book findById(String id) {
        for (Book book : DataStore.BOOKS) {
            if (book.getId().equalsIgnoreCase(id)) return book;
        }
        return null;
    }

    public Book addBook(String title, String author, String publisher, String categoryId, int quantity) {
        Book book = new Book(DataStore.nextBookId(), title, author, publisher, categoryId, quantity);
        DataStore.BOOKS.add(book);
        return book;
    }

    public Book updateBook(String bookId, String title, String author, String publisher, String categoryId, int quantity) {
        for (Book book : DataStore.BOOKS) {
            if (book.getId().equalsIgnoreCase(bookId)) {
                book.setTitle(title);
                book.setAuthor(author);
                book.setPublisher(publisher);
                book.setCategoryId(categoryId);
                book.setQuantity(quantity);
                return book;
            }
        }
        return null;
    }

    public boolean deleteBook(String bookId) {
        for (BorrowRecord record : DataStore.BORROW_RECORDS) {
            if (record.getBookId().equalsIgnoreCase(bookId) && !record.isReturned()) {
                return false;
            }
        }

        for (int i = 0; i < DataStore.BOOKS.size(); i++) {
            if (DataStore.BOOKS.get(i).getId().equalsIgnoreCase(bookId)) {
                DataStore.BOOKS.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean hasBook(String bookId) {
        return findById(bookId) != null;
    }
}