import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class BorrowRequestService {
    private static final int MAX_BOOKS_PER_REQUEST = 3;
    private static final int PICKUP_WINDOW_DAYS = 3;

    public PendingBorrowRequest createRequest(Member member, List<String> bookIds) {
        if (getBorrowFailureReason(member, bookIds) != null) {
            return null;
        }
        List<String> validBookIds = new ArrayList<>();
        Map<Book, Integer> requestedCounts = new HashMap<>();
        for (String bookId : bookIds) {
            Book book = new BookService().findById(bookId);
            requestedCounts.put(book, requestedCounts.getOrDefault(book, 0) + 1);
            validBookIds.add(book.getId());
        }

        for (Map.Entry<Book, Integer> entry : requestedCounts.entrySet()) {
            entry.getKey().setQuantity(entry.getKey().getQuantity() - entry.getValue());
        }

        PendingBorrowRequest request = new PendingBorrowRequest(
                DataStore.nextPendingBorrowId(), member.getId(), validBookIds, LocalDate.now());
        DataStore.PENDING_BORROW_REQUESTS.add(request);
        return request;
    }

    public String getBorrowFailureReason(Member member, List<String> bookIds) {
        cleanupExpiredRequests();
        if (member == null || !member.isApproved()) {
            return "tài khoản chưa được duyệt";
        }
        if (member.isBlocked()) {
            return "tài khoản đang bị khóa";
        }

        BorrowService borrowService = new BorrowService();
        if (borrowService.hasUnreturnedBook(member.getId())) {
            return "bạn đang mượn sách chưa trả";
        }
        if (borrowService.hasUnpaidFine(member.getId())) {
            return "bạn còn tiền phạt chưa thanh toán";
        }
        if (bookIds == null || bookIds.isEmpty()) {
            return "giỏ sách trống";
        }
        if (bookIds.size() > MAX_BOOKS_PER_REQUEST) {
            return "mỗi lần mượn tối đa 3 quyển sách";
        }

        Map<String, Integer> requestedCounts = new HashMap<>();
        BookService bookService = new BookService();
        for (String bookId : bookIds) {
            Book book = bookService.findById(bookId);
            if (book == null) {
                return "không tìm thấy sách trong giỏ";
            }
            int requestedCount = requestedCounts.getOrDefault(book.getId(), 0) + 1;
            if (requestedCount > book.getQuantity()) {
                return "số lượng sách còn lại không đủ";
            }
            requestedCounts.put(book.getId(), requestedCount);
        }
        return null;
    }

    public List<PendingBorrowRequest> getPendingRequests() {
        cleanupExpiredRequests();
        List<PendingBorrowRequest> result = new ArrayList<>();
        for (PendingBorrowRequest request : DataStore.PENDING_BORROW_REQUESTS) {
            if (!request.isApproved()) {
                result.add(request);
            }
        }
        return result;
    }

    public PendingBorrowRequest approveRequest(String requestId) {
        cleanupExpiredRequests();
        for (PendingBorrowRequest request : DataStore.PENDING_BORROW_REQUESTS) {
            if (request.getId().equalsIgnoreCase(requestId) && !request.isApproved()) {
                request.setApproved(true);
                return request;
            }
        }
        return null;
    }

    public List<PendingBorrowRequest> getRequestsByMember(String memberId) {
        cleanupExpiredRequests();
        List<PendingBorrowRequest> result = new ArrayList<>();
        for (PendingBorrowRequest request : DataStore.PENDING_BORROW_REQUESTS) {
            if (request.getMemberId().equals(memberId)) {
                result.add(request);
            }
        }
        return result;
    }

    public PendingBorrowRequest findById(String requestId) {
        cleanupExpiredRequests();
        for (PendingBorrowRequest request : DataStore.PENDING_BORROW_REQUESTS) {
            if (request.getId().equalsIgnoreCase(requestId)) {
                return request;
            }
        }
        return null;
    }

    public BorrowRecord createBorrowRecordDirectly(String memberId, String bookId) {
        String failureReason = getDirectBorrowFailureReason(memberId, bookId);
        if (failureReason != null) {
            return null;
        }

        Member member = new MemberService().findById(memberId);
        Book book = new BookService().findById(bookId);
        book.setQuantity(book.getQuantity() - 1);
        BorrowRecord record = new BorrowRecord(
                DataStore.nextBorrowId(), member.getId(), book.getId(), LocalDate.now(), LocalDate.now().plusDays(14));
        DataStore.BORROW_RECORDS.add(record);
        return record;
    }

    public String getDirectBorrowFailureReason(String memberId, String bookId) {
        cleanupExpiredRequests();
        Member member = new MemberService().findById(memberId);
        if (member == null) {
            return "khong tim thay hoi vien voi ID " + memberId;
        }
        if (!member.isApproved()) {
            return "hoi vien chua duoc duyet";
        }
        if (member.isBlocked()) {
            return "tai khoan hoi vien dang bi khoa";
        }

        BorrowService borrowService = new BorrowService();
        if (borrowService.hasUnreturnedBook(member.getId())) {
            return "hoi vien dang co sach chua tra";
        }
        if (borrowService.hasUnpaidFine(member.getId())) {
            return "hoi vien con tien phat chua thanh toan";
        }

        Book book = new BookService().findById(bookId);
        if (book == null) {
            return "khong tim thay sach voi ID " + bookId;
        }
        if (book.getQuantity() <= 0) {
            return "sach khong con so luong kha dung";
        }
        return null;
    }

    private void cleanupExpiredRequests() {
        LocalDate today = LocalDate.now();
        Iterator<PendingBorrowRequest> requests = DataStore.PENDING_BORROW_REQUESTS.iterator();
        while (requests.hasNext()) {
            PendingBorrowRequest request = requests.next();
            if (!request.isApproved()
                    && today.isAfter(request.getRequestDate().plusDays(PICKUP_WINDOW_DAYS))) {
                for (String bookId : request.getBookIds()) {
                    Book book = new BookService().findById(bookId);
                    if (book != null) {
                        book.setQuantity(book.getQuantity() + 1);
                    }
                }
                requests.remove();
            }
        }
    }
}
