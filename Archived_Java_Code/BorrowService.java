import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class BorrowService {
    private final DataStore dataStore;
    private final BookService bookService;
    private final MemberService memberService;

    public BorrowService() {
        this(DataStore.getInstance(), new BookService(), new MemberService());
    }

    public BorrowService(DataStore dataStore, BookService bookService, MemberService memberService) {
        this.dataStore = java.util.Objects.requireNonNull(dataStore);
        this.bookService = java.util.Objects.requireNonNull(bookService);
        this.memberService = java.util.Objects.requireNonNull(memberService);
    }

    public String getDirectBorrowFailureReason(Member member, Book book) {
        if (member == null || memberService.findById(member.getId()) != member) return "khong tim thay hoi vien";
        if (!member.isApproved()) return "hoi vien chua duoc duyet";
        if (member.isBlocked()) return "tai khoan hoi vien dang bi khoa";
        if (hasUnreturnedBook(member.getId())) return "hoi vien dang co sach chua tra";
        if (hasUnpaidFine(member.getId())) return "hoi vien con tien phat chua thanh toan";
        if (book == null || bookService.findById(book.getId()) != book) return "khong tim thay sach";
        if (book.getQuantity() <= 0) return "sach khong con so luong kha dung";
        return null;
    }

    public BorrowRecord createBorrowRecordDirectly(Member member, Book book) {
        if (getDirectBorrowFailureReason(member, book) != null) return null;
        book.setQuantity(book.getQuantity() - 1);
        BorrowRecord record = new BorrowRecord(dataStore.nextBorrowRecordId(), member.getId(), book.getId(),
                LocalDate.now(), LocalDate.now().plusDays(14));
        dataStore.borrowRecords().add(record);
        return record;
    }

    // Group 2 - Borrow records and returns
    public BorrowRecord borrowBook(Member member, String bookId) {
        return borrowBook(member, bookService.findById(bookId));
    }

    public BorrowRecord borrowBook(Member member, Book book) {
        if (member == null || !member.isApproved() || member.isBlocked()) {
            return null;
        }

        if (book == null || bookService.findById(book.getId()) != book || book.getQuantity() <= 0) {
            return null;
        }
        book.setQuantity(book.getQuantity() - 1);
        BorrowRecord record = new BorrowRecord(
                dataStore.nextBorrowRecordId(), member.getId(), book.getId(), LocalDate.now(), LocalDate.now().plusDays(14));
        dataStore.borrowRecords().add(record);
        return record;
    }

    public BorrowRecord returnBook(String borrowId) {
        return returnBook(findById(borrowId));
    }

    public BorrowRecord returnBook(BorrowRecord target) {
        for (BorrowRecord record : dataStore.borrowRecords()) {
            if (record == target && !record.isReturned()) {
                record.setReturnDate(LocalDate.now());
                long lateDays = ChronoUnit.DAYS.between(record.getDueDate(), record.getReturnDate());
                record.setFine(Math.max(0, lateDays) * 5000);
                Book book = bookService.findById(record.getBookId());
                if (book != null) {
                    book.setQuantity(book.getQuantity() + 1);
                }
                Member member = memberService.findById(record.getMemberId());
                if (member != null && record.getFine() > 0) {
                    member.setBlocked(true);
                }
                return record;
            }
        }
        return null;
    }

    public List<BorrowRecord> getHistory(String memberId) {
        List<BorrowRecord> result = new ArrayList<>();
        for (BorrowRecord record : dataStore.borrowRecords()) {
            if (record.getMemberId().equals(memberId)) {
                result.add(record);
            }
        }
        return result;
    }

    public List<BorrowRecord> getBooksToReturnForMember(String memberId) {
        List<BorrowRecord> result = new ArrayList<>();
        for (BorrowRecord record : dataStore.borrowRecords()) {
            if (record.getMemberId().equals(memberId) && !record.isReturned()) {
                result.add(record);
            }
        }
        return result;
    }

    public List<BorrowRecord> getAllActiveBorrowRecords() {
        List<BorrowRecord> result = new ArrayList<>();
        for (BorrowRecord record : dataStore.borrowRecords()) {
            if (!record.isReturned()) {
                result.add(record);
            }
        }
        return result;
    }

    public List<BorrowRecord> getOverdue() {
        List<BorrowRecord> result = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (BorrowRecord record : dataStore.borrowRecords()) {
            if (!record.isReturned() && record.getDueDate().isBefore(today)) {
                result.add(record);
            }
        }
        return result;
    }

    public List<BorrowRecord> getAllBorrowRecords() {
        return dataStore.borrowRecords();
    }

    public BorrowRecord findById(String borrowId) {
        for (BorrowRecord record : dataStore.borrowRecords()) {
            if (record.getId().equalsIgnoreCase(borrowId)) {
                return record;
            }
        }
        return null;
    }

    public boolean hasUnreturnedBook(String memberId) {
        for (BorrowRecord record : dataStore.borrowRecords()) {
            if (record.getMemberId().equalsIgnoreCase(memberId) && !record.isReturned()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasUnpaidFine(String memberId) {
        for (BorrowRecord record : dataStore.borrowRecords()) {
            if (record.getMemberId().equalsIgnoreCase(memberId) && !record.isDemoFineOnly()
                    && record.getFine() > 0 && !record.isFinePaid()) {
                return true;
            }
        }
        return false;
    }
}