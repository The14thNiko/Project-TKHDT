import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;

public class BookService {
    private static final int MAX_BOOKS_PER_REQUEST = 3;
    private static final int PICKUP_WINDOW_DAYS = 3;

    private final DataStore dataStore;
    private final Map<String, List<Book>> cartsByMember = new HashMap<>();

    public BookService() {
        this(DataStore.getInstance());
    }

    public BookService(DataStore dataStore) {
        this.dataStore = Objects.requireNonNull(dataStore, "dataStore");
    }

    // Group 1 - Book management and search.
    public List<Book> search(String keyword) {
        List<Book> result = new ArrayList<>();
        if (keyword == null) return result;
        String lower = keyword.toLowerCase();
        for (Book book : dataStore.books()) {
            if (book.getTitle().toLowerCase().contains(lower)
                    || book.getAuthor().toLowerCase().contains(lower)
                    || book.getPublisher().toLowerCase().contains(lower)) {
                result.add(book);
            }
        }
        return result;
    }

    public Book findById(String id) {
        if (id == null) return null;
        for (Book book : dataStore.books()) {
            if (book.getId().equalsIgnoreCase(id)) return book;
        }
        return null;
    }

    public Book addBook(String title, String author, String publisher, String categoryId, int quantity) {
        Book book = new Book(DataStore.nextBookId(), title, author, publisher, categoryId, quantity);
        dataStore.books().add(book);
        return book;
    }

    public Book updateBook(String bookId, String title, String author, String publisher, String categoryId, int quantity) {
        Book book = findById(bookId);
        if (book == null) return null;
        book.setTitle(title);
        book.setAuthor(author);
        book.setPublisher(publisher);
        book.setCategoryId(categoryId);
        book.setQuantity(quantity);
        return book;
    }

    public boolean deleteBook(String bookId) {
        for (BorrowRecord record : dataStore.borrowRecords()) {
            if (record.getBookId().equalsIgnoreCase(bookId) && !record.isReturned()) return false;
        }
        Book book = findById(bookId);
        return book != null && dataStore.books().remove(book);
    }

    public boolean hasBook(String bookId) {
        return findById(bookId) != null;
    }

    // Group 2 - Member-specific shopping carts.
    public List<Book> getCartItems(Member member) {
        return List.copyOf(getCart(member));
    }

    public boolean addBookToCart(Member member, Book book) {
        return addBookToCart(member, book, 1);
    }

    public boolean addBookToCart(Member member, Book book, int quantity) {
        if (member == null || book == null || quantity <= 0 || findById(book.getId()) != book) return false;
        List<Book> cart = getCart(member);
        if (quantity > book.getQuantity() - countCopies(cart, book.getId())) return false;
        for (int i = 0; i < quantity; i++) cart.add(book);
        return true;
    }

    public boolean removeBookFromCart(Member member, Book book) {
        return member != null && book != null && getCart(member).remove(book);
    }

    public void clearCart(Member member) {
        if (member != null) getCart(member).clear();
    }

    public void printBorrowCart(Member member) {
        cleanupExpiredRequests();
        List<Book> cart = getCart(member);
        System.out.println("\n=== GIO SACH ===");
        System.out.printf("%-5s %-8s %-35s %-12s %-35s%n",
                "STT", "ID", "Ten sach", "Trong gio", "Trang thai");
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (Book book : cart) counts.put(book.getId(), counts.getOrDefault(book.getId(), 0) + 1);
        int row = 1;
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            Book book = findById(entry.getKey());
            System.out.printf("%-5d %-8s %-35s %-12d %-35s%n", row++, entry.getKey(),
                    book == null ? "Khong tim thay sach" : book.getTitle(), entry.getValue(),
                    book == null ? "Het" : getBookStatus(book));
        }
    }

    // Group 3 - Borrow-request lifecycle.
    public PendingRequest createBorrowRequest(Member member, List<Book> requestedBooks) {
        if (getBorrowFailureReason(member, requestedBooks) != null) return null;
        List<Book> cart = getCart(member);
        Map<Book, Integer> requestedCounts = new HashMap<>();
        List<String> bookIds = new ArrayList<>();
        for (Book book : requestedBooks) {
            if (!cart.contains(book)) return null;
            requestedCounts.put(book, requestedCounts.getOrDefault(book, 0) + 1);
            bookIds.add(book.getId());
        }
        for (Map.Entry<Book, Integer> entry : requestedCounts.entrySet()) {
            entry.getKey().setQuantity(entry.getKey().getQuantity() - entry.getValue());
        }
        PendingRequest request = new PendingRequest(DataStore.nextPendingRequestId(), member.getId(), bookIds,
                LocalDate.now());
        dataStore.pendingRequests().add(request);
        for (Book book : requestedBooks) cart.remove(book);
        return request;
    }

    public String getBorrowFailureReason(Member member, List<Book> requestedBooks) {
        cleanupExpiredRequests();
        if (member == null || !member.isApproved()) return "tài khoản chưa được duyệt";
        if (member.isBlocked()) return "tài khoản đang bị khóa";
        if (hasUnreturnedBook(member.getId())) return "bạn đang mượn sách chưa trả";
        if (hasUnpaidFine(member.getId())) return "bạn còn tiền phạt chưa thanh toán";
        if (requestedBooks == null || requestedBooks.isEmpty()) return "giỏ sách trống";
        if (requestedBooks.size() > MAX_BOOKS_PER_REQUEST) return "mỗi lần mượn tối đa 3 quyển sách";
        Map<String, Integer> requestedCounts = new HashMap<>();
        for (Book requested : requestedBooks) {
            if (requested == null || findById(requested.getId()) != requested) return "không tìm thấy sách trong giỏ";
            int count = requestedCounts.getOrDefault(requested.getId(), 0) + 1;
            if (count > requested.getQuantity()) return "số lượng sách còn lại không đủ";
            requestedCounts.put(requested.getId(), count);
        }
        return null;
    }

    public List<PendingRequest> getPendingRequests() {
        cleanupExpiredRequests();
        List<PendingRequest> result = new ArrayList<>();
        for (PendingRequest request : dataStore.pendingRequests()) {
            if (request.getRequestType() == PendingRequest.RequestType.BORROW && !request.isApproved()) result.add(request);
        }
        return result;
    }

    public List<PendingRequest> getPendingRequests(Member member) {
        List<PendingRequest> result = new ArrayList<>();
        if (member == null) return result;
        for (PendingRequest request : getPendingRequests()) {
            if (request.getMemberId().equalsIgnoreCase(member.getId())) result.add(request);
        }
        return result;
    }

    public PendingRequest findPendingRequestById(String requestId) {
        cleanupExpiredRequests();
        if (requestId == null) return null;
        for (PendingRequest request : dataStore.pendingRequests()) {
            if (request.getId().equalsIgnoreCase(requestId)) return request;
        }
        return null;
    }

    public PendingRequest approveBorrowRequest(PendingRequest request) {
        PendingRequest stored = findPendingRequest(request);
        if (stored == null || stored.getRequestType() != PendingRequest.RequestType.BORROW || stored.isApproved()) return null;
        stored.setApproved(true);
        for (String bookId : stored.getBookIds()) {
            BorrowRecord record = new BorrowRecord(dataStore.nextBorrowRecordId(), stored.getMemberId(), bookId,
                    LocalDate.now(), LocalDate.now().plusDays(14));
            dataStore.borrowRecords().add(record);
        }
        return stored;
    }

    public boolean rejectBorrowRequest(PendingRequest request) {
        PendingRequest stored = findPendingRequest(request);
        if (stored == null || stored.getRequestType() != PendingRequest.RequestType.BORROW || stored.isApproved()) return false;
        for (String bookId : stored.getBookIds()) {
            Book book = findById(bookId);
            if (book != null) book.setQuantity(book.getQuantity() + 1);
        }
        return dataStore.pendingRequests().remove(stored);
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
                    case "1" -> selectBookForCart(member, books, scanner);
                    case "2" -> { continue searchLoop; }
                    case "0" -> { return; }
                    default -> error("Lua chon khong hop le.");
                }
            }
        }
    }

    public void requestBorrowBooks(Member member, Scanner scanner) {
        while (true) {
            List<Book> cart = getCart(member);
            if (cart.isEmpty()) System.out.println("[INFO] Gio sach trong.");
            else printBorrowCart(member);
            System.out.println("1. Them sach vao gio");
            if (!cart.isEmpty()) System.out.println("2. Tien hanh muon sach");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            String choice = scanner.nextLine();
            if (choice.equals("1")) searchBooks(member, scanner);
            else if (choice.equals("2") && !cart.isEmpty()) checkoutCart(member, scanner);
            else if (choice.equals("0")) return;
            else error("Lua chon khong hop le.");
        }
    }

    private void selectBookForCart(Member member, List<Book> searchResults, Scanner scanner) {
        if (searchResults.isEmpty()) return;
        System.out.print("Nhap ID sach muon muon: ");
        String bookId = scanner.nextLine().trim();
        Book selected = null;
        for (Book book : searchResults) {
            if (book.getId().equalsIgnoreCase(bookId)) { selected = book; break; }
        }
        if (selected == null || findById(selected.getId()) != selected) {
            error("ID sach khong nam trong ket qua tim kiem hoac sach khong con ton tai.");
            return;
        }
        int available = selected.getQuantity() - countCopies(getCart(member), selected.getId());
        if (available <= 0) { error("Sach khong con so luong de them vao gio."); return; }
        int quantity;
        while (true) {
            System.out.print("Nhap so luong sach muon them vao gio: ");
            try { quantity = Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { error("So luong khong hop le."); continue; }
            if (quantity <= 0) error("So luong phai lon hon 0.");
            else if (quantity > available) error("So luong sach con lai khong du, vui long nhap lai.");
            else break;
        }
        while (true) {
            System.out.print("Ban muon them sach \"" + selected.getTitle() + "\" voi so luong "
                    + quantity + " vao gio? (y/n): ");
            String confirmation = scanner.nextLine().trim();
            if (confirmation.equalsIgnoreCase("n")) { System.out.println("[INFO] Da huy thao tac them sach vao gio."); return; }
            if (confirmation.equalsIgnoreCase("y")) {
                if (addBookToCart(member, selected, quantity))
                    System.out.println("[OK] Da them " + quantity + " \"" + selected.getTitle() + "\" vao gio sach.");
                else error("Sach khong con du so luong de them vao gio.");
                return;
            }
            error("Vui long nhap y hoac n.");
        }
    }

    private void checkoutCart(Member member, Scanner scanner) {
        List<Book> cart = getCart(member);
        Map<String, Integer> selectedCounts = new LinkedHashMap<>();
        int selectedTotal = 0;
        while (selectedTotal < MAX_BOOKS_PER_REQUEST) {
            System.out.print("Nhap ID hoac ten sach muon muon (nhap 0 de tiep tuc): ");
            String input = scanner.nextLine().trim();
            if (input.equals("0")) break;
            Book selected = findBookInCart(input, cart);
            if (selected == null) { error("Khong tim thay sach hoac ten sach khong duy nhat; vui long nhap ID."); continue; }
            int alreadySelected = selectedCounts.getOrDefault(selected.getId(), 0);
            int selectable = Math.min(countCopies(cart, selected.getId()) - alreadySelected,
                    selected.getQuantity() - alreadySelected);
            if (selectable <= 0) { error("Sach khong con so luong kha dung trong gio va thu vien."); continue; }
            while (true) {
                System.out.print("Nhap so luong (con duoc chon " + Math.min(selectable, MAX_BOOKS_PER_REQUEST - selectedTotal) + " quyen): ");
                int quantity;
                try { quantity = Integer.parseInt(scanner.nextLine().trim()); }
                catch (NumberFormatException e) { error("So luong khong hop le."); continue; }
                if (quantity <= 0) error("So luong phai lon hon 0.");
                else if (quantity > MAX_BOOKS_PER_REQUEST - selectedTotal) error("Muon qua nhieu, moi lan chi duoc muon toi da 3 quyen.");
                else if (quantity > selectable) error("So luong sach trong gio hoac trong thu vien khong du.");
                else { selectedCounts.put(selected.getId(), alreadySelected + quantity); selectedTotal += quantity; break; }
            }
        }
        if (selectedCounts.isEmpty()) { error("Ban chua chon sach de muon."); return; }

        List<Book> requestedBooks = new ArrayList<>();
        System.out.println("\n========================================\n  BIEU MAU THONG TIN MUON SACH\n========================================");
        System.out.println("Ma hoi vien: " + member.getId());
        System.out.println("Ho ten: " + member.getFullName());
        System.out.println("Username: " + member.getUsername());
        System.out.println("Danh sach sach muon:");
        for (Map.Entry<String, Integer> entry : selectedCounts.entrySet()) {
            Book book = findById(entry.getKey());
            if (book == null) { error("Sach khong con ton tai trong he thong."); return; }
            System.out.println("- " + book.getTitle() + " | ID: " + book.getId()
                    + " | So luong: " + entry.getValue() + " | Trang thai: " + getBookStatus(book));
            for (int i = 0; i < entry.getValue(); i++) requestedBooks.add(book);
        }
        while (true) {
            System.out.print("Xac nhan muon sach? (y/n): ");
            String confirmation = scanner.nextLine().trim();
            if (confirmation.equalsIgnoreCase("n")) { System.out.println("[INFO] Da huy yeu cau muon sach; gio sach duoc giu nguyen."); return; }
            if (!confirmation.equalsIgnoreCase("y")) { error("Vui long nhap y hoac n."); continue; }
            String failure = getBorrowFailureReason(member, requestedBooks);
            if (failure != null) { System.out.println("Muon sach that bai vi ly do " + failure + "."); return; }
            PendingRequest request = createBorrowRequest(member, requestedBooks);
            if (request == null) { System.out.println("Muon sach that bai vi ly do khong du so luong sach."); return; }
            System.out.println("Yeu cau muon sach thanh cong, vui long lam thu tuc muon trong vong 3 ngay. Mã yêu cầu: " + request.getId());
            return;
        }
    }

    private List<Book> getCart(Member member) {
        if (member == null) return new ArrayList<>();
        return cartsByMember.computeIfAbsent(member.getId(), ignored -> new ArrayList<>());
    }

    private PendingRequest findPendingRequest(PendingRequest target) {
        return target == null ? null : findPendingRequestById(target.getId());
    }

    private String getBookStatus(Book book) {
        for (PendingRequest request : getPendingRequests()) {
            if (request.getBookIds().contains(book.getId())) return "Cho (con " + book.getQuantity() + " quyen kha dung)";
        }
        return book.getQuantity() <= 0 ? "Hết" : "Trực tuyến (con " + book.getQuantity() + " quyen)";
    }

    private Book findBookInCart(String input, List<Book> cart) {
        Book match = null;
        for (Book item : cart) {
            Book book = findById(item.getId());
            if (book != null && (book.getId().equalsIgnoreCase(input) || book.getTitle().equalsIgnoreCase(input))) {
                if (match != null && !match.getId().equalsIgnoreCase(book.getId())) return null;
                match = book;
            }
        }
        return match;
    }

    private int countCopies(List<Book> cart, String bookId) {
        int count = 0;
        for (Book book : cart) if (book.getId().equalsIgnoreCase(bookId)) count++;
        return count;
    }

    private boolean hasUnreturnedBook(String memberId) {
        for (BorrowRecord record : dataStore.borrowRecords())
            if (record.getMemberId().equalsIgnoreCase(memberId) && !record.isReturned()) return true;
        return false;
    }

    private boolean hasUnpaidFine(String memberId) {
        for (BorrowRecord record : dataStore.borrowRecords())
            if (record.getMemberId().equalsIgnoreCase(memberId) && !record.isDemoFineOnly()
                    && record.getFine() > 0 && !record.isFinePaid()) return true;
        return false;
    }

    private void cleanupExpiredRequests() {
        LocalDate today = LocalDate.now();
        Iterator<PendingRequest> requests = dataStore.pendingRequests().iterator();
        while (requests.hasNext()) {
            PendingRequest request = requests.next();
            if (request.getRequestType() == PendingRequest.RequestType.BORROW && !request.isApproved()
                    && today.isAfter(request.getRequestDate().plusDays(PICKUP_WINDOW_DAYS))) {
                for (String bookId : request.getBookIds()) {
                    Book book = findById(bookId);
                    if (book != null) book.setQuantity(book.getQuantity() + 1);
                }
                requests.remove();
            }
        }
    }

    private void error(String message) { System.out.println("[ERROR] " + message); }
}
