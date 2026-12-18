import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class PendingRequest {
    public enum RequestType {
        BORROW,
        MEMBER_REGISTRATION
    }

    private final String id;
    private final RequestType requestType;
    private final String memberId;
    private final String userId;
    private final List<String> bookIds;
    private final LocalDate requestDate;
    private boolean approved;
    private LocalDate approvalDate;

    public PendingRequest(String id, String memberId, List<String> bookIds, LocalDate requestDate) {
        this(id, RequestType.BORROW, memberId, memberId, bookIds, requestDate);
    }

    public PendingRequest(String id, String userId, LocalDate requestDate) {
        this(id, RequestType.MEMBER_REGISTRATION, userId, userId, Collections.emptyList(), requestDate);
    }

    public PendingRequest(String id, RequestType requestType, String memberId, String userId,
            List<String> bookIds, LocalDate requestDate) {
        this.id = Objects.requireNonNull(id, "id");
        this.requestType = Objects.requireNonNull(requestType, "requestType");
        this.memberId = memberId;
        this.userId = userId;
        this.bookIds = new ArrayList<>(bookIds == null ? Collections.emptyList() : bookIds);
        this.requestDate = Objects.requireNonNull(requestDate, "requestDate");
    }

    public String getId() { return id; }
    public RequestType getRequestType() { return requestType; }
    public String getMemberId() { return memberId; }
    public String getUserId() { return userId; }
    public List<String> getBookIds() { return Collections.unmodifiableList(bookIds); }
    public LocalDate getRequestDate() { return requestDate; }
    public boolean isApproved() { return approved; }
    public LocalDate getApprovalDate() { return approvalDate; }

    public void setApproved(boolean approved) {
        this.approved = approved;
        this.approvalDate = approved ? LocalDate.now() : null;
    }

    public void setApprovalDate(LocalDate approvalDate) {
        this.approvalDate = approvalDate;
        this.approved = approvalDate != null;
    }
}