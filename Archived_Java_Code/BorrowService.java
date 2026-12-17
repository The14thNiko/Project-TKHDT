import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class BorrowService {
    public BorrowRecord borrowBook(Member member, String bookId) {
        if (member == null || !member.isApproved() || member.isBlocked()) {
            return null;
        }

        Book book = new BookService().findById(bookId);
        if (book == null || book.getQuantity() <= 0) {
            return null;
        }
        book.setQuantity(book.getQuantity() - 1);
        BorrowRecord record = new BorrowRecord(
                DataStore.nextBorrowId(), member.getId(), book.getId(), LocalDate.now(), LocalDate.now().plusDays(14));
        DataStore.BORROW_RECORDS.add(record);
        return record;
    }

    public BorrowRecord returnBook(String borrowId) {
        for (BorrowRecord record : DataStore.BORROW_RECORDS) {
            if (record.getId().equalsIgnoreCase(borrowId) && !record.isReturned()) {
                record.setReturnDate(LocalDate.now());
                long lateDays = ChronoUnit.DAYS.between(record.getDueDate(), record.getReturnDate());
                record.setFine(Math.max(0, lateDays) * 5000);
                Book book = new BookService().findById(record.getBookId());
                if (book != null) {
                    book.setQuantity(book.getQuantity() + 1);
                }
                Member member = new MemberService().findById(record.getMemberId());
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
        for (BorrowRecord record : DataStore.BORROW_RECORDS) {
            if (record.getMemberId().equals(memberId)) {
                result.add(record);
            }
        }
        return result;
    }

    public List<BorrowRecord> getBooksToReturnForMember(String memberId) {
        List<BorrowRecord> result = new ArrayList<>();
        for (BorrowRecord record : DataStore.BORROW_RECORDS) {
            if (record.getMemberId().equals(memberId) && !record.isReturned()) {
                result.add(record);
            }
        }
        return result;
    }

    public List<BorrowRecord> getAllActiveBorrowRecords() {
        List<BorrowRecord> result = new ArrayList<>();
        for (BorrowRecord record : DataStore.BORROW_RECORDS) {
            if (!record.isReturned()) {
                result.add(record);
            }
        }
        return result;
    }

    public List<BorrowRecord> getOverdue() {
        List<BorrowRecord> result = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (BorrowRecord record : DataStore.BORROW_RECORDS) {
            if (!record.isReturned() && record.getDueDate().isBefore(today)) {
                result.add(record);
            }
        }
        return result;
    }

    public List<BorrowRecord> getAllBorrowRecords() {
        return DataStore.BORROW_RECORDS;
    }

    public BorrowRecord findById(String borrowId) {
        for (BorrowRecord record : DataStore.BORROW_RECORDS) {
            if (record.getId().equalsIgnoreCase(borrowId)) {
                return record;
            }
        }
        return null;
    }

    public boolean hasUnreturnedBook(String memberId) {
        for (BorrowRecord record : DataStore.BORROW_RECORDS) {
            if (record.getMemberId().equalsIgnoreCase(memberId) && !record.isReturned()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasUnpaidFine(String memberId) {
        for (BorrowRecord record : DataStore.BORROW_RECORDS) {
            if (record.getMemberId().equalsIgnoreCase(memberId) && !record.isDemoFineOnly()
                    && record.getFine() > 0 && !record.isFinePaid()) {
                return true;
            }
        }
        return false;
    }
}