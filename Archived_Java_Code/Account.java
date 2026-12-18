public class Account {
    private String username;
    private String password;
    private final Role role;
    private boolean active;
    private final String ownerId;

    public Account(String username, String password, Role role, boolean active, String ownerId) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.active = active;
        this.ownerId = ownerId;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Role getRole() { return role; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public String getOwnerId() { return ownerId; }
}