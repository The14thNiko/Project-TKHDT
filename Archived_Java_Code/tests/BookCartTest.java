public class BookCartTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        BookService service = new BookService(DataStore.getInstance());
        Member first = new MemberService().findById("HV1");
        Member second = new MemberService().findById("HV2");
        Book book = service.findById("BK1");
        int stock = book.getQuantity();

        check(service.addBookToCart(second, book), "Could not add book");
        check(service.addBookToCart(second, book), "Could not add second copy");
        check(!service.addBookToCart(second, book, 0), "Zero quantity accepted");
        check(!service.addBookToCart(second, book, stock), "Excess quantity accepted");
        check(service.getCartItems(first).isEmpty(), "Carts were shared");
        check(service.getCartItems(second).size() == 2, "Cart copies missing");
        try {
            service.getCartItems(second).clear();
            throw new AssertionError("Cart list can be changed directly");
        } catch (UnsupportedOperationException expected) {
            // Cart changes must go through BookService methods.
        }

        check(service.removeBookFromCart(second, book), "Could not remove a copy");
        check(service.getCartItems(second).size() == 1, "Remove did not affect exactly one copy");
        service.clearCart(second);
        check(service.getCartItems(second).isEmpty(), "Could not clear cart");

        second.setBlocked(true);
        check(service.addBookToCart(second, book), "Could not add blocked member's book to cart");
        check(service.createBorrowRequest(second, java.util.List.of(book)) == null,
                "Blocked member's request should fail");
        check(book.getQuantity() == stock && service.getCartItems(second).size() == 1,
                "Rejected checkout changed stock or cart");
        second.setBlocked(false);
        service.clearCart(second);

        book.setQuantity(0);
        check(!service.addBookToCart(first, book), "Out-of-stock book accepted");
        book.setQuantity(stock);
        check(service.addBookToCart(second, book), "Could not add book after stock restore");
        PendingRequest request = service.createBorrowRequest(second, java.util.List.of(book));
        check(request != null && request.getRequestType() == PendingRequest.RequestType.BORROW,
                "Borrow request was not created with BORROW type");
        check(service.getCartItems(second).isEmpty(), "Checkout did not remove requested copy");
        check(book.getQuantity() == stock - 1, "Checkout did not reserve a copy");
        check(service.rejectBorrowRequest(request), "Borrow request rejection failed");
        check(book.getQuantity() == stock, "Rejected request did not restore stock");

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
        System.out.println("Book service cart tests passed.");
    }
}
