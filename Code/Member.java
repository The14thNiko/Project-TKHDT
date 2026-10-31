public class Member extends User {
    private String dateOfBirth = "Trống";
    private String address = "Trống";
    private String contactInfo = "Trống";
    private String accountInfo = "Trống";
    private boolean approved;
    private boolean blocked;

    public Member(String id, String fullName, String username, String password, boolean approved) {
        super(id, fullName, username, password, Role.MEMBER);
        this.approved = approved;
        this.blocked = false;
    }

    public boolean isApproved() { return approved; }
    public void setApproved(boolean approved) { this.approved = approved; }
    public boolean isBlocked() { return blocked; }
    public void setBlocked(boolean blocked) { this.blocked = blocked; }
    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getContactInfo() { return contactInfo; }
    public void setContactInfo(String contactInfo) { this.contactInfo = contactInfo; }
    public String getAccountInfo() { return accountInfo; }
    public void setAccountInfo(String accountInfo) { this.accountInfo = accountInfo; }
}