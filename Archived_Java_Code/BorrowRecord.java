import java.time.LocalDate;

public class BorrowRecord {
    private final String id;
    private final String memberId;
    private final String bookId;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;
    private double fine;
    private boolean finePaid;
    private boolean demoFineOnly;

    public BorrowRecord(String id, String memberId, String bookId, LocalDate borrowDate, LocalDate dueDate) {
        this.id = id;
        this.memberId = memberId;
        this.bookId = bookId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.finePaid = false;
    }

    public String getId() { return id; }
    public String getMemberId() { return memberId; }
    public String getBookId() { return bookId; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public double getFine() { return fine; }
    public void setFine(double fine) { this.fine = fine; }
    public boolean isFinePaid() { return finePaid; }
    public void setFinePaid(boolean finePaid) { this.finePaid = finePaid; }
    public boolean isDemoFineOnly() { return demoFineOnly; }
    public void setDemoFineOnly(boolean demoFineOnly) { this.demoFineOnly = demoFineOnly; }
    public boolean isReturned() { return returnDate != null; }
}