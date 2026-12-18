import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class DataStore {
    public static final List<Category> CATEGORIES = new ArrayList<>();
    public static final List<Book> BOOKS = new ArrayList<>();
    public static final List<Member> MEMBERS = new ArrayList<>();
    public static final List<Librarian> LIBRARIANS = new ArrayList<>();
    public static final List<Account> ACCOUNTS = new ArrayList<>();
    public static final List<BorrowRecord> BORROW_RECORDS = new ArrayList<>();
    public static final List<Notification> NOTIFICATIONS = new ArrayList<>();
    public static final List<PendingRequest> PENDING_REQUESTS = new ArrayList<>();
    public static final List<PaymentTransaction> PAYMENTS = new ArrayList<>();
    private static final DataStore INSTANCE = new DataStore();

    private static int categorySeq = 1;
    private static int bookSeq = 1;
    private static int memberSeq = 1;
    private static int librarianSeq = 1;
    private static int borrowSeq = 1;
    private static int notificationSeq = 1;
    private static int pendingRequestSeq = 1;
    private static int paymentSeq = 1;

    static {
        seed();
    }

    private DataStore() {}

    public static DataStore getInstance() { return INSTANCE; }

    public List<BorrowRecord> borrowRecords() { return BORROW_RECORDS; }
    public List<Book> books() { return BOOKS; }
    public List<PendingRequest> pendingRequests() { return PENDING_REQUESTS; }
    public String nextBorrowRecordId() { return nextBorrowId(); }

    public boolean saveMember(Member member) {
        int index = MEMBERS.indexOf(member);
        if (index < 0) return false;
        MEMBERS.set(index, member);
        return true;
    }

    public static String nextCategoryId() { return "CAT" + categorySeq++; }
    public static String nextBookId() { return "BK" + bookSeq++; }
    public static String nextMemberId() { return "HV" + memberSeq++; }
    public static String nextLibrarianId() { return "TT" + librarianSeq++; }
    public static String nextBorrowId() { return "PM" + borrowSeq++; }
    public static String nextNotificationId() { return "TB" + notificationSeq++; }
    public static String nextPendingRequestId() { return "YC" + pendingRequestSeq++; }
    public static String nextPaymentId() { return "GD" + paymentSeq++; }

    public static void seed() {
        if (!CATEGORIES.isEmpty()) return;

        Category cn = new Category(nextCategoryId(), "Cong nghe");
        Category lit = new Category(nextCategoryId(), "Van hoc");
        Category sci = new Category(nextCategoryId(), "Khoa hoc");
        Category his = new Category(nextCategoryId(), "Lich su");
        Category art = new Category(nextCategoryId(), "My thuat");
        Category mat = new Category(nextCategoryId(), "Toan hoc");
        CATEGORIES.add(cn);
        CATEGORIES.add(lit);
        CATEGORIES.add(sci);
        CATEGORIES.add(his);
        CATEGORIES.add(art);
        CATEGORIES.add(mat);

        BOOKS.add(new Book(nextBookId(), "Java Co Ban", "Nguyen A", "NXB Tre", cn.getId(), 5));
        BOOKS.add(new Book(nextBookId(), "Lap trinh huong doi tuong", "Tran B", "NXB Giao Duc", cn.getId(), 3));
        BOOKS.add(new Book(nextBookId(), "De Men Phieu Luu Ky", "To Hoai", "NXB Kim Dong", lit.getId(), 2));
        Book theStranger = new Book(nextBookId(), "The Stranger", "Albert Camus", "Vintage International", lit.getId(), 3);
        BOOKS.add(theStranger);
        BOOKS.add(new Book(nextBookId(), "Metamorphosis", "Franz Kafka", "Dover Publications", lit.getId(), 3));
        BOOKS.add(new Book(nextBookId(), "The Little Prince", "Antoine de Saint-Exupery", "Reynal & Hitchcock", lit.getId(), 4));
        BOOKS.add(new Book(nextBookId(), "Clean Code", "Robert C. Martin", "Prentice Hall", cn.getId(), 3));
        Book requestedBook = new Book(nextBookId(), "The Pragmatic Programmer", "Andrew Hunt and David Thomas",
                "Addison-Wesley", cn.getId(), 3);
        BOOKS.add(requestedBook);
        requestedBook.setQuantity(requestedBook.getQuantity() - 1);

        Member member = new Member(nextMemberId(), "Nguyen Van A", "hoivien", "123", true);
        member.setDateOfBirth("15/05/1990");
        member.setAddress("12 Nguyen Trai, Quan 1, TP Ho Chi Minh");
        member.setContactInfo("nguyenvana@example.com | 0901234567");
        member.setAccountInfo("Loai tai khoan: Hoi vien");
        Member niko = new Member(nextMemberId(), "Niko", "Niko", "1", true);
        Librarian librarian = new Librarian(nextLibrarianId(), "Thu thu", "thuthu", "123");
        MEMBERS.add(member);
        MEMBERS.add(niko);
        LIBRARIANS.add(librarian);
        ACCOUNTS.add(new Account(member.getUsername(), member.getPassword(), Role.MEMBER, true, member.getId()));
        ACCOUNTS.add(new Account(niko.getUsername(), niko.getPassword(), Role.MEMBER, true, niko.getId()));
        ACCOUNTS.add(new Account(librarian.getUsername(), librarian.getPassword(), Role.LIBRARIAN, true, librarian.getId()));

        LocalDate overdueBorrowDate = LocalDate.now().minusDays(20);
        BorrowRecord demoFineRecord = new BorrowRecord(nextBorrowId(), member.getId(), theStranger.getId(),
                overdueBorrowDate, overdueBorrowDate.plusDays(14));
        demoFineRecord.setReturnDate(LocalDate.now().minusDays(1));
        demoFineRecord.setFine(5000);
        demoFineRecord.setDemoFineOnly(true);
        BORROW_RECORDS.add(demoFineRecord);

        LocalDate nikoBorrowDate = LocalDate.now().minusDays(30);
        BorrowRecord nikoReadingRecord = new BorrowRecord(nextBorrowId(), niko.getId(), theStranger.getId(),
                nikoBorrowDate, nikoBorrowDate.plusDays(14));
        nikoReadingRecord.setReturnDate(nikoBorrowDate.plusDays(14));
        BORROW_RECORDS.add(nikoReadingRecord);
        PENDING_REQUESTS.add(new PendingRequest(nextPendingRequestId(), member.getId(),
                List.of(requestedBook.getId()), LocalDate.now()));

        NOTIFICATIONS.add(new Notification(nextNotificationId(), "Thong bao", "Thu vien mo cua tu 7h den 17h."));
    }
}