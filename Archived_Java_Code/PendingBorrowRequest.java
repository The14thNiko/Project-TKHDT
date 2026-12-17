import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PendingBorrowRequest {
    private final String id;
    private final String memberId;
    private final List<String> bookIds;
    private final LocalDate requestDate;
    private boolean approved;

    public PendingBorrowRequest(String id, String memberId, List<String> bookIds, LocalDate requestDate) {
        this.id = id;
        this.memberId = memberId;
        this.bookIds = new ArrayList<>(bookIds);
        this.requestDate = requestDate;
        this.approved = false;
    }

    public String getId() { return id; }
    public String getMemberId() { return memberId; }
    public List<String> getBookIds() { return new ArrayList<>(bookIds); }
    public LocalDate getRequestDate() { return requestDate; }
    public boolean isApproved() { return approved; }
    public void setApproved(boolean approved) { this.approved = approved; }
}
