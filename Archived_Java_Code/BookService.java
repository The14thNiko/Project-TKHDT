import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class BookService {
    private final Map<String, BookCart> memberCarts = new HashMap<>();
    private BookCart bookCart;
    private final BorrowRequestService borrowRequestService = new BorrowRequestService();

    public BookCart getCart(Member member) {
        bookCart = memberCarts.computeIfAbsent(member.getId(), id -> new BookCart());
        return bookCart;
    }

    public boolean addBookToCart(Member member, Book book, int quantity) {
        if (member == null || book == null || quantity <= 0 || findById(book.getId()) != book) {
            return false;
        }
        BookCart cart = getCart(member);
        if (quantity > book.getQuantity() - countCopies(cart, book.getId())) {
            return false;
        }
        for (int i = 0; i < quantity; i++) {
            cart.addItem(book);
        }
        return true;
    }

    public void searchBooks(Member member, Scanner scanner) {
        searchLoop: while (true) {
            System.out.print("Nhap tu khoa tim kiem: ");
            String keyword = scanner.nextLine();
            List<Book> books = search(keyword);
            if (books.isEmpty()) {
                System.out.println("Khong tim thay sach phu hop voi tu khoa \"" + keyword
                        + "\" trong he thong thu vien.");
                continue;
            }
            System.out.println("He thong tim thay " + books.size() + " ket qua phu hop:");
            System.out.printf("%-5s %-8s %-35s %-30s %-25s%n",
                    "STT", "ID", "Ten Sach", "Tac Gia", "NXB (Nha xuat ban)");
            for (int i = 0; i < books.size(); i++) {
                Book book = books.get(i);
                System.out.printf("%-5d %-8s %-35s %-30s %-25s%n",
                        i + 1, book.getId(), book.getTitle(), book.getAuthor(), book.getPublisher());
            }
            while (true) {
                System.out.println("1. Them vao gio sach");
                System.out.println("2. Tim kiem lai");
                System.out.println("0. Quay lai menu hoi vien");
                System.out.print("Chon: ");
                switch (scanner.nextLine()) {
                    case "1" -> addBookToCart(member, books, scanner);
                    case "2" -> { continue searchLoop; }
                    case "0" -> { return; }
                    default -> error("Lua chon khong hop le.");
                }
            }
        }
    }

    public void addBookToCart(Member member, List<Book> searchResults, Scanner scanner) {
        if (searchResults.isEmpty()) {
            error("Khong co sach trong ket qua tim kiem de them vao gio.");
            return;
        }
        System.out.print("Nhap ID sach muon muon: ");
        String bookId = scanner.nextLine().trim();
        Book selected = null;
        for (Book book : searchResults) {
            if (book.getId().equalsIgnoreCase(bookId)) {
                selected = book;
                break;
            }
        }
        if (selected == null || findById(selected.getId()) != selected) {
            error("ID sach khong nam trong ket qua tim kiem hoac sach khong con ton tai.");
            return;
        }
        int available = selected.getQuantity() - countCopies(getCart(member), selected.getId());
        if (available <= 0) {
            error("Sach khong con so luong de them vao gio.");
            return;
        }
        int quantity;
        while (true) {
            System.out.print("Nhap so luong sach muon them vao gio: ");
            try {
                quantity = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                error("So luong khong hop le.");
                continue;
            }
            if (quantity <= 0) {
                error("So luong phai lon hon 0.");
            } else if (quantity > available) {
                error("So luong sach con lai khong du, vui long nhap lai.");
            } else {
                break;
            }
        }
        while (true) {
            System.out.print("Ban muon them sach \"" + selected.getTitle() + "\" voi so luong "
                    + quantity + " vao gio? (y/n): ");
            String confirmation = scanner.nextLine().trim();
            if (confirmation.equalsIgnoreCase("n")) {
                System.out.println("[INFO] Da huy thao tac them sach vao gio.");
                return;
            }
            if (confirmation.equalsIgnoreCase("y")) {
                if (addBookToCart(member, selected, quantity)) {
                    System.out.println("[OK] Da them " + quantity + " \"" + selected.getTitle() + "\" vao gio sach.");
                } else {
                    error("Sach khong con du so luong de them vao gio.");
                }
                return;
            }
            error("Vui long nhap y hoac n.");
        }
    }

    public void requestBorrowBooks(Member member, Scanner scanner) {
        BookCart cart = getCart(member);
        while (true) {
            borrowRequestService.getPendingRequests();
            boolean empty = cart.getItems().isEmpty();
            if (empty) {
                System.out.println("[INFO] Gio sach trong.");
            } else {
                printBorrowCart(member);
            }
            System.out.println("1. Them sach vao gio");
            if (!empty) System.out.println("2. Tien hanh muon sach");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            String choice = scanner.nextLine();
            if (choice.equals("1")) {
                searchBooks(member, scanner);
            } else if (choice.equals("2") && !empty) {
                checkoutCart(member, cart, scanner);
            } else if (choice.equals("0")) {
                return;
            } else {
                error("Lua chon khong hop le.");
            }
        }
    }

    public void printBorrowCart(Member member) {
        BookCart cart = getCart(member);
        System.out.println("\n=== GIO SACH ===");
        System.out.printf("%-5s %-8s %-35s %-12s %-35s%n",
                "STT", "ID", "Ten sach", "Trong gio", "Trang thai");
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (Book book : cart.getItems()) {
            counts.put(book.getId(), counts.getOrDefault(book.getId(), 0) + 1);
        }
        int row = 1;
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            Book book = findById(entry.getKey());
            System.out.printf("%-5d %-8s %-35s %-12d %-35s%n", row++, entry.getKey(),
                    book == null ? "Khong tim thay sach" : book.getTitle(), entry.getValue(),
                    book == null ? "Het" : getBookStatus(book));
        }
    }

    private String getBookStatus(Book book) {
        for (PendingBorrowRequest request : borrowRequestService.getPendingRequests()) {
            for (String id : request.getBookIds()) {
                if (id.equalsIgnoreCase(book.getId())) {
                    return "Cho (con " + book.getQuantity() + " quyen kha dung)";
                }
            }
        }
        return book.getQuantity() <= 0 ? "Hết" : "Trực tuyến (con " + book.getQuantity() + " quyen)";
    }

    private void checkoutCart(Member member, BookCart cart, Scanner scanner) {
        Map<String, Integer> selectedCounts = new LinkedHashMap<>();
        int selectedTotal = 0;
        while (selectedTotal < 3) {
            System.out.print("Nhap ID hoac ten sach muon muon (nhap 0 de tiep tuc): ");
            String input = scanner.nextLine().trim();
            if (input.equals("0")) break;
            Book selected = findBookInCart(input, cart);
            if (selected == null) {
                error("Khong tim thay sach hoac ten sach khong duy nhat; vui long nhap ID.");
                continue;
            }
            int alreadySelected = selectedCounts.getOrDefault(selected.getId(), 0);
            int selectable = Math.min(countCopies(cart, selected.getId()) - alreadySelected,
                    selected.getQuantity() - alreadySelected);
            if (selectable <= 0) {
                error("Sach khong con so luong kha dung trong gio va thu vien.");
                continue;
            }
            while (true) {
                System.out.print("Nhap so luong (con duoc chon " + Math.min(selectable, 3 - selectedTotal)
                        + " quyen): ");
                int quantity;
                try {
                    quantity = Integer.parseInt(scanner.nextLine().trim());
                } catch (NumberFormatException e) {
                    error("So luong khong hop le.");
                    continue;
                }
                if (quantity <= 0) {
                    error("So luong phai lon hon 0.");
                } else if (quantity > 3 - selectedTotal) {
                    error("Muon qua nhieu, moi lan chi duoc muon toi da 3 quyen.");
                } else if (quantity > selectable) {
                    error("So luong sach trong gio hoac trong thu vien khong du.");
                } else {
                    selectedCounts.put(selected.getId(), alreadySelected + quantity);
                    selectedTotal += quantity;
                    break;
                }
            }
        }
        if (selectedCounts.isEmpty()) {
            error("Ban chua chon sach de muon.");
            return;
        }
        List<String> requestedIds = new ArrayList<>();
        System.out.println("\n========================================\n  BIEU MAU THONG TIN MUON SACH\n========================================");
        System.out.println("Ma hoi vien: " + member.getId());
        System.out.println("Ho ten: " + member.getFullName());
        System.out.println("Username: " + member.getUsername());
        System.out.println("Danh sach sach muon:");
        for (Map.Entry<String, Integer> entry : selectedCounts.entrySet()) {
            Book book = findById(entry.getKey());
            if (book == null) {
                error("Sach khong con ton tai trong he thong.");
                return;
            }
            System.out.println("- " + book.getTitle() + " | ID: " + book.getId()
                    + " | So luong: " + entry.getValue() + " | Trang thai: " + getBookStatus(book));
            for (int i = 0; i < entry.getValue(); i++) requestedIds.add(book.getId());
        }
        while (true) {
            System.out.print("Xac nhan muon sach? (y/n): ");
            String confirmation = scanner.nextLine().trim();
            if (confirmation.equalsIgnoreCase("n")) {
                System.out.println("[INFO] Da huy yeu cau muon sach; gio sach duoc giu nguyen.");
                return;
            }
            if (!confirmation.equalsIgnoreCase("y")) {
                error("Vui long nhap y hoac n.");
                continue;
            }
            String failure = borrowRequestService.getBorrowFailureReason(member, requestedIds);
            if (failure != null) {
                System.out.println("Muon sach that bai vi ly do " + failure + ".");
                return;
            }
            PendingBorrowRequest request = borrowRequestService.createRequest(member, requestedIds);
            if (request == null) {
                System.out.println("Muon sach that bai vi ly do khong du so luong sach.");
                return;
            }
            for (String id : requestedIds) cart.removeItem(findById(id));
            System.out.println("Yeu cau muon sach thanh cong, vui long lam thu tuc muon trong vong 3 ngay. "
                    + "Mã yêu cầu: " + request.getId());
            return;
        }
    }

    private Book findBookInCart(String input, BookCart cart) {
        Book match = null;
        for (Book item : cart.getItems()) {
            Book book = findById(item.getId());
            if (book != null && (book.getId().equalsIgnoreCase(input) || book.getTitle().equalsIgnoreCase(input))) {
                if (match != null && !match.getId().equalsIgnoreCase(book.getId())) return null;
                match = book;
            }
        }
        return match;
    }

    private int countCopies(BookCart cart, String bookId) {
        int count = 0;
        for (Book book : cart.getItems()) {
            if (book.getId().equalsIgnoreCase(bookId)) count++;
        }
        return count;
    }

    private void error(String message) {
        System.out.println("[ERROR] " + message);
    }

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