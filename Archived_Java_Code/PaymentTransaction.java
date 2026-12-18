import java.time.LocalDateTime;

public class PaymentTransaction {
    private final String id;
    private final String borrowRecordId;
    private final String memberId;
    private final double amount;
    private final boolean success;
    private final String message;
    private final LocalDateTime createdAt;

    public PaymentTransaction(String id, String borrowRecordId, String memberId, double amount, boolean success, String message) {
        this.id = id;
        this.borrowRecordId = borrowRecordId;
        this.memberId = memberId;
        this.amount = amount;
        this.success = success;
        this.message = message;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getBorrowRecordId() { return borrowRecordId; }
    public String getMemberId() { return memberId; }
    public double getAmount() { return amount; }
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
