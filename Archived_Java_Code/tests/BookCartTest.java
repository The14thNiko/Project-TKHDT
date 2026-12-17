import java.util.Scanner;

public class BookCartTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        BookService service = new BookService();
        Member first = new MemberService().findById("HV1");
        Member second = new MemberService().findById("HV2");
        Book book = service.findById("BK1");
        int stock = book.getQuantity();
        check(service.addBookToCart(second, book, 2), "Could not add copies");
        check(!service.addBookToCart(second, book, 0), "Zero quantity accepted");
        check(!service.addBookToCart(second, book, stock), "Excess quantity accepted");
        check(service.getCart(first).getItems().isEmpty(), "Carts were shared");
        check(service.getCart(second).getItems().size() == 2, "Cart copies missing");
        try {
            service.getCart(second).getItems().clear();
            throw new AssertionError("Cart list can be changed directly");
        } catch (UnsupportedOperationException expected) {
            // Cart changes must go through its methods.
        }

        service.requestBorrowBooks(second, new Scanner("2\nBK1\n1\n0\nn\n0\n"));
        check(service.getCart(second).getItems().size() == 2, "Cancellation changed cart");
        check(book.getQuantity() == stock, "Cancellation changed stock");

        second.setBlocked(true);
        service.requestBorrowBooks(second, new Scanner("2\nBK1\n1\n0\ny\n0\n"));
        check(service.getCart(second).getItems().size() == 2 && book.getQuantity() == stock,
            "Blocked checkout changed cart or stock");
        second.setBlocked(false);

        book.setQuantity(0);
        check(!service.addBookToCart(first, book, 1), "Out-of-stock book accepted");
        service.requestBorrowBooks(second, new Scanner("2\nBK1\n0\n0\n"));
        check(service.getCart(second).getItems().size() == 2, "Out-of-stock checkout changed cart");
        book.setQuantity(stock);

        service.requestBorrowBooks(second, new Scanner("2\nBK1\n1\n0\ny\n0\n"));
        check(service.getCart(second).getItems().size() == 1, "Checkout removed wrong copies");
        check(book.getQuantity() == stock - 1, "Checkout did not reserve a copy");
        check(new BorrowRequestService().getRequestsByMember(second.getId()).size() == 1,
                "Borrow request was not created");
        check(service.getCart(second).removeItem(book), "Could not remove copy");
        check(service.addBookToCart(second, book, 1), "Could not add after removal");
        service.getCart(second).clearCart();
        check(service.getCart(second).getItems().isEmpty(), "Could not clear cart");

        User librarian = new Librarian("T1", "Librarian", "01/01/2000", "Address",
                "Contact", "librarian", "pass");
        check(librarian.getDateOfBirth().equals("01/01/2000")
                && librarian.getAddress().equals("Address")
                && librarian.getContactInfo().equals("Contact"), "Inherited fields not initialized");
        librarian.setAddress("Updated");
        check(librarian.getAddress().equals("Updated"), "Inherited setter failed");
        Member member = new Member("M1", "Member", "02/02/2000", "Home", "Phone", "m", "p", true);
        check(member.getDateOfBirth().equals("02/02/2000") && member.getAddress().equals("Home")
                && member.getContactInfo().equals("Phone"), "Member fields not initialized");
        System.out.println("Book cart and inheritance tests passed.");
    }
}