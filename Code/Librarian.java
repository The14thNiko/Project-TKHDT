public class Librarian extends User {
    public Librarian(String id, String fullName, String username, String password) {
        super(id, fullName, username, password, Role.LIBRARIAN);
    }
}