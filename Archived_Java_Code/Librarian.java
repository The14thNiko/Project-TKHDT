public class Librarian extends User {
    public Librarian(String id, String fullName, String username, String password) {
        this(id, fullName, "Trống", "Trống", "Trống", username, password);
    }

    public Librarian(String id, String fullName, String dateOfBirth, String address, String contactInfo,
                     String username, String password) {
        super(id, fullName, dateOfBirth, address, contactInfo, username, password, Role.LIBRARIAN);
    }
}