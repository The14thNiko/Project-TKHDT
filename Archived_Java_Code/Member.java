public class Member extends User {
    private String accountInfo = "Trống";
    private boolean approved;
    private boolean blocked;

    public Member(String id, String fullName, String username, String password, boolean approved) {
        this(id, fullName, "Trống", "Trống", "Trống", username, password, approved);
    }

    public Member(String id, String fullName, String dateOfBirth, String address, String contactInfo,
                  String username, String password, boolean approved) {
        super(id, fullName, dateOfBirth, address, contactInfo, username, password, Role.MEMBER);
        this.approved = approved;
        this.blocked = false;
    }

    public boolean isApproved() { return approved; }
    public void setApproved(boolean approved) { this.approved = approved; }
    public boolean isBlocked() { return blocked; }
    public void setBlocked(boolean blocked) { this.blocked = blocked; }
    public String getAccountInfo() { return accountInfo; }
    public void setAccountInfo(String accountInfo) { this.accountInfo = accountInfo; }
}