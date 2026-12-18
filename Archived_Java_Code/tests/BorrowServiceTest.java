import java.util.List;

public class BorrowServiceTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        DataStore dataStore = DataStore.getInstance();
        BookService bookService = new BookService(dataStore);
        MemberService memberService = new MemberService(dataStore);
        BorrowService borrowService = new BorrowService(dataStore, bookService, memberService);
        Member member = memberService.findById("HV2");
        Book book = bookService.findById("BK1");
        int originalQuantity = book.getQuantity();

        check(bookService.addBookToCart(member, book), "Could not add book to cart");
        PendingRequest rejectedRequest = bookService.createBorrowRequest(member, List.of(book));
        check(rejectedRequest != null, "Request was not created");
        check(book.getQuantity() == originalQuantity - 1, "Request did not reserve stock");
        check(bookService.rejectBorrowRequest(rejectedRequest), "Request was not rejected");
        check(book.getQuantity() == originalQuantity, "Rejected request did not release stock");
        check(bookService.findPendingRequestById(rejectedRequest.getId()) == null,
                "Rejected request remains stored");

        check(bookService.addBookToCart(member, book), "Could not add second book to cart");
        PendingRequest approvedRequest = bookService.createBorrowRequest(member, List.of(book));
        check(approvedRequest != null, "Second request was not created");
        PendingRequest approved = bookService.approveBorrowRequest(approvedRequest);
        check(approved != null && approved.isApproved() && approved.getApprovalDate() != null,
                "Request was not approved");
        check(bookService.approveBorrowRequest(approvedRequest) == null, "Already approved request approved twice");
        BorrowRecord record = borrowService.findById(dataStore.borrowRecords()
                .get(dataStore.borrowRecords().size() - 1).getId());
        check(record != null && record.getMemberId().equals(member.getId())
                && record.getBookId().equals(book.getId()), "Approval did not create its loan record");
        check(borrowService.returnBook(record) == record && record.isReturned(), "Record return failed");
        check(book.getQuantity() == originalQuantity, "Returning record did not restore stock");

        BorrowRecord directRecord = borrowService.createBorrowRecordDirectly(member, book);
        check(directRecord != null && book.getQuantity() == originalQuantity - 1,
                "Direct loan was not created");
        check(borrowService.returnBook(directRecord) == directRecord, "Direct loan return failed");
        check(book.getQuantity() == originalQuantity, "Direct return did not restore stock");
        System.out.println("Borrow service tests passed.");
    }
}
