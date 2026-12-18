import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LibrarySystem {
    private final Scanner scanner = new Scanner(System.in);
    private final AuthService authService = new AuthService();
    private final BookService bookService = new BookService(DataStore.getInstance());
    private final MemberService memberService = new MemberService();
    private final BorrowService borrowService = new BorrowService(DataStore.getInstance(), bookService, memberService);
    private final NotificationService notificationService = new NotificationService();
    private final FineService fineService = new FineService();
    private final CategoryService categoryService = new CategoryService();
    private final PaymentService paymentService = new PaymentService();

    private void printHeader(String title) {
        System.out.println();
        System.out.println("========================================");
        System.out.println("  " + title);
        System.out.println("========================================");
    }

    private void printSection(String title) {
        System.out.println();
        System.out.println("--- " + title + " ---");
    }

    private void printSuccess(String message) {
        System.out.println("[OK] " + message);
    }

    private void printInfo(String message) {
        System.out.println("[INFO] " + message);
    }

    private void printError(String message) {
        System.out.println("[ERROR] " + message);
    }

    private void printLine(String message) {
        System.out.println(message);
    }

    private void printMenuTitle(String title) {
        printHeader(title);
    }

    public void run() {
        while (true) {
            printMenuTitle("HE THONG QUAN LY THU VIEN");
            System.out.println("1. Dang nhap");
            System.out.println("2. Dang ky hoi vien");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> loginFlow();
                case "2" -> registerFlow();
                case "0" -> {
                    printSuccess("Tam biet.");
                    return;
                }
                default -> printError("Lua chon khong hop le.");
            }
        }
    }

    private void loginFlow() {
        printHeader("DANG NHAP");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.println("Nhap Q neu ban quen mat khau.");
        System.out.print("Password: ");
        String password = scanner.nextLine();
        if (password.equals("Q")) {
            recoverPasswordFlow();
            return;
        }

        User user = authService.login(username, password);
        if (user == null) {
            printError("Dang nhap that bai.");
            return;
        }

        printSuccess("Dang nhap thanh cong: " + user.getFullName());
        if (user.getRole() == Role.LIBRARIAN) {
            librarianMenu((Librarian) user);
        } else {
            memberMenu((Member) user);
        }
    }

    private void recoverPasswordFlow() {
        printHeader("KHOI PHUC MAT KHAU");
        while (true) {
            System.out.println("1. Khoi phuc bang email");
            System.out.println("2. Khoi phuc bang so dien thoai");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            String choice = scanner.nextLine();

            if (choice.equals("0")) {
                return;
            }
            if (!choice.equals("1") && !choice.equals("2")) {
                printError("Lua chon khong hop le.");
                continue;
            }

            boolean emailRecovery = choice.equals("1");
            while (true) {
                System.out.print(emailRecovery ? "Nhap email: " : "Nhap so dien thoai: ");
                String contact = scanner.nextLine();
                boolean valid = emailRecovery
                        ? contact.matches("[A-Za-z0-9.!#$%&'*+/=?^_`{|}~-]+@[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?(?:\\.[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?)+")
                        : contact.matches("[0-9]{10}");
                if (!valid) {
                    printError(emailRecovery ? "Email khong dung dinh dang." : "So dien thoai phai gom dung 10 chu so (0-9).");
                    continue;
                }

                printSuccess("Da gui ma xac nhan qua " + (emailRecovery ? "email." : "so dien thoai."));
                return;
            }
        }
    }

    private void registerFlow() {
        printHeader("DANG KY HOI VIEN");
        String fullName = readRequiredRegistrationField("Ho ten: ");
        String dateOfBirth = readRequiredRegistrationField("Ngay thang nam sinh: ");
        String address = readRequiredRegistrationField("Dia chi: ");
        String contactInfo = readRequiredRegistrationField("Thong tin lien he (email/so dien thoai): ");
        String username = readRequiredRegistrationField("Username: ");
        String password = readRequiredRegistrationField("Password: ");
        User user = authService.register(fullName, username, password, Role.MEMBER);
        if (user == null) {
            printError("Dang ky that bai. Username co the da ton tai.");
            return;
        }
        Member member = (Member) user;
        member.setDateOfBirth(dateOfBirth);
        member.setAddress(address);
        member.setContactInfo(contactInfo);
        member.setAccountInfo("Loai tai khoan: Hoi vien");
        printSuccess("Da dang ky. Ma hoi vien: " + user.getId() + " (cho duyet)");
    }

    private String readRequiredRegistrationField(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            printError("Thong tin nay khong duoc de trong.");
        }
    }

    private void memberMenu(Member member) {
        while (true) {
            printMenuTitle("MENU HOI VIEN");
            System.out.println("1. Quan ly thong tin ca nhan");
            System.out.println("2. Tim kiem sach");
            System.out.println("3. Muon sach");
            System.out.println("4. Xem lich su muon tra");
            System.out.println("5. Xem thong bao thu vien");
            System.out.println("6. Xem thong tin sach can tra");
            System.out.println("7. Cap nhat mat khau");
            System.out.println("0. Dang xuat");
            System.out.print("Chon: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> manageMemberProfile(member);
                case "2" -> bookService.searchBooks(member, scanner);
                case "3" -> bookService.requestBorrowBooks(member, scanner);
                case "4" -> showHistory(member);
                case "5" -> showNotifications();
                case "6" -> manageBooksToReturn(member);
                case "7" -> changePassword(member);
                case "0" -> { return; }
                default -> printError("Lua chon khong hop le.");
            }
        }
    }

    private void librarianMenu(Librarian librarian) {
        while (true) {
            printMenuTitle("MENU THU THU");
            System.out.println("1. Quan ly thong tin hoi vien");
            System.out.println("2. Quan ly danh muc sach");
            System.out.println("3. Duyet hoi vien");
            System.out.println("4. Duyet yeu cau muon sach");
            System.out.println("5. Dang tin thu vien");
            System.out.println("6. Xem danh sach sach muon qua han");
            System.out.println("7. Xem danh sach muon tra");
            System.out.println("8. Quan ly sach");
            System.out.println("9. Xu ly tra sach");
            System.out.println("10. Xem thong bao thu vien");
            System.out.println("0. Dang xuat");
            System.out.print("Chon: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> manageMemberInfo(librarian);
                case "2" -> manageCategory();
                case "3" -> approveMemberFlow();
                case "4" -> approveBorrowRequestFlow();
                case "5" -> postNotification();
                case "6" -> showOverdue();
                case "7" -> showAllBorrowRecords();
                case "8" -> manageBookFlow();
                case "9" -> returnBookFlow();
                case "10" -> showNotifications();
                case "0" -> { return; }
                default -> printError("Lua chon khong hop le.");
            }
        }
    }

    private void manageMemberProfile(Member member) {
        printHeader("THONG TIN CA NHAN");
        System.out.println("Ma hoi vien: " + member.getId());
        System.out.println("Ho ten: " + member.getFullName());
        System.out.println("Username: " + member.getUsername());
        System.out.println("Ngay thang nam sinh: " + member.getDateOfBirth());
        System.out.println("Dia chi: " + member.getAddress());
        System.out.println("Thong tin lien he: " + member.getContactInfo());
        System.out.println("Thong tin tai khoan: " + member.getAccountInfo());
        System.out.println("Trang thai: " + (member.isApproved() ? "Da duyet" : "Cho duyet"));
        System.out.println("Bi khoa: " + (member.isBlocked() ? "Co" : "Khong"));

        if (!confirm("Ban co muon cap nhat thong tin khong? (Y/N): ")) {
            return;
        }

        System.out.println("1. Full Name");
        System.out.println("2. Date of Birth");
        System.out.println("3. Address");
        System.out.println("4. Contact Info");
        System.out.print("Chon: ");
        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            printError("Lua chon khong hop le.");
            return;
        }
        if (choice < 1 || choice > 4) {
            printError("Lua chon khong hop le.");
            return;
        }
        System.out.print("Nhap gia tri moi: ");
        String newValue = scanner.nextLine();
        if (memberService.updateMember(member, choice, newValue)) {
            printSuccess("Cap nhat thong tin ca nhan thanh cong.");
        } else {
            printError("Cap nhat thong tin ca nhan that bai.");
        }
    }

    private void changePassword(Member member) {
        System.out.print("Nhap mat khau hien tai: ");
        String current = scanner.nextLine();
        System.out.print("Nhap mat khau moi: ");
        String newPassword = scanner.nextLine();
        if (!member.getPassword().equals(current)) {
            printError("Mat khau hien tai sai.");
            return;
        }
        member.setPassword(newPassword);
        for (Account account : DataStore.ACCOUNTS) {
            if (account.getOwnerId().equals(member.getId())) {
                account.setPassword(newPassword);
            }
        }
        printSuccess("Doi mat khau thanh cong. Vui long dang nhap lai.");
    }

    private void manageMemberInfo(Librarian librarian) {
        while (true) {
            printHeader("QUAN LY HOI VIEN");
            System.out.println("1. Xem danh sach hoi vien");
            System.out.println("2. Tim kiem hoi vien theo ID");
            System.out.println("3. Xem chi tiet hoi vien");
            System.out.println("4. Cap nhat thong tin hoi vien");
            System.out.println("5. Doi mat khau thu thu");
            System.out.println("6. Xoa hoi vien");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> listMembers();
                case "2" -> searchMemberById();
                case "3" -> showMemberDetailFlow();
                case "4" -> updateMemberFlow();
                case "5" -> changeLibrarianPasswordFlow(librarian);
                case "6" -> deleteMemberFlow();
                case "0" -> { return; }
                default -> printError("Lua chon khong hop le.");
            }
        }
    }

    private void listMembers() {
        System.out.println("\n===== DANH SACH HOI VIEN =====");
        for (Member member : memberService.getAllMembers()) {
            System.out.println(member.getId() + " | " + member.getFullName() + " | " + member.getUsername() + " | "
                    + (member.isApproved() ? "Da duyet" : "Cho duyet") + " | " + (member.isBlocked() ? "Bi khoa" : "Hoat dong"));
        }
    }

    private void searchMemberById() {
        System.out.print("Nhap ID hoi vien: ");
        String memberId = scanner.nextLine();
        Member member = memberService.findById(memberId);
        if (member == null) {
            printError("Khong tim thay hoi vien.");
            return;
        }
        printSuccess("Tim thay hoi vien: " + member.getFullName());
    }

    private void showMemberDetailFlow() {
        System.out.print("Nhap ID hoi vien: ");
        String memberId = scanner.nextLine();
        Member member = memberService.findById(memberId);
        if (member == null) {
            printError("Khong tim thay hoi vien.");
            return;
        }
        System.out.println("\n=== THONG TIN CHI TIET HOI VIEN ===");
        System.out.println("ID: " + member.getId());
        System.out.println("Ho ten: " + member.getFullName());
        System.out.println("Username: " + member.getUsername());
        System.out.println("Ngay thang nam sinh: " + member.getDateOfBirth());
        System.out.println("Dia chi: " + member.getAddress());
        System.out.println("Thong tin lien he: " + member.getContactInfo());
        System.out.println("Thong tin tai khoan: " + member.getAccountInfo());
        System.out.println("Trang thai duyet: " + (member.isApproved() ? "Da duyet" : "Cho duyet"));
        System.out.println("Trang thai tai khoan: " + (member.isBlocked() ? "Bi khoa" : "Hoat dong"));
    }

    private void updateMemberFlow() {
        System.out.print("Nhap ID hoi vien can cap nhat: ");
        String memberId = scanner.nextLine();
        Member member = memberService.findById(memberId);
        if (member == null) {
            printError("Khong tim thay hoi vien.");
            return;
        }

        System.out.print("Ho ten moi (Enter de giu \"" + member.getFullName() + "\"): ");
        String fullName = scanner.nextLine();
        if (fullName.trim().isEmpty()) {
            fullName = member.getFullName();
        }

        System.out.print("Username moi (Enter de giu \"" + member.getUsername() + "\"): ");
        String username = scanner.nextLine();
        if (username.trim().isEmpty()) {
            username = member.getUsername();
        }

        if (memberService.updateMember(memberId, fullName, username)) {
            printSuccess("Cap nhat hoi vien thanh cong.");
        } else {
            printError("Cap nhat that bai (co the trung username).");
        }
    }

    private void changeLibrarianPasswordFlow(Librarian librarian) {
        System.out.print("Nhap mat khau hien tai: ");
        String currentPassword = scanner.nextLine();
        if (!librarian.getPassword().equals(currentPassword)) {
            printError("Mat khau hien tai khong dung.");
            return;
        }

        System.out.print("Nhap mat khau moi: ");
        String newPassword = scanner.nextLine();
        if (newPassword.trim().isEmpty()) {
            printError("Mat khau moi khong duoc de trong.");
            return;
        }
        librarian.setPassword(newPassword);
        for (Account account : DataStore.ACCOUNTS) {
            if (account.getOwnerId().equalsIgnoreCase(librarian.getId())) {
                account.setPassword(newPassword);
                break;
            }
        }
        printSuccess("Doi mat khau thu thu thanh cong.");
    }

    private void deleteMemberFlow() {
        System.out.print("Nhap ID hoi vien can xoa: ");
        String memberId = scanner.nextLine().trim();
        Member member = memberService.findById(memberId);
        if (member == null) {
            printError("Khong tim thay hoi vien.");
            return;
        }
        if (!confirm("Ban co muon xoa hoi vien " + member.getFullName() + " khong? (y/n): ")) {
            printInfo("Da huy xoa hoi vien.");
            return;
        }

        String failureReason = memberService.getDeleteMemberFailureReason(memberId);
        if (failureReason != null) {
            printError("Xoa hoi vien that bai vi " + failureReason + ".");
            return;
        }
        if (memberService.deleteMember(memberId)) {
            printSuccess("Xoa hoi vien thanh cong.");
        } else {
            printError("Xoa hoi vien that bai.");
        }
    }

    private boolean confirm(String prompt) {
        while (true) {
            System.out.print(prompt);
            String answer = scanner.nextLine().trim();
            if (answer.equalsIgnoreCase("y")) {
                return true;
            }
            if (answer.equalsIgnoreCase("n")) {
                return false;
            }
            printError("Vui long nhap y hoac n.");
        }
    }

    private void manageCategory() {
        while (true) {
            printHeader("QUAN LY DANH MUC");
            System.out.println("1. Xem danh muc");
            System.out.println("2. Tim kiem danh muc");
            System.out.println("3. Them danh muc");
            System.out.println("4. Cap nhat danh muc");
            System.out.println("5. Xoa danh muc");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> {
                    for (Category category : categoryService.getAll()) {
                        System.out.println(category.getId() + " | " + category.getName());
                    }
                }
                case "2" -> {
                    System.out.print("Nhap tu khoa: ");
                    String keyword = scanner.nextLine();
                    List<Category> categories = categoryService.search(keyword);
                    if (categories.isEmpty()) {
                        printError("Khong tim thay danh muc phu hop.");
                    } else {
                        for (Category category : categories) {
                            System.out.println(category.getId() + " | " + category.getName());
                        }
                    }
                }
                case "3" -> {
                    System.out.print("Ten danh muc: ");
                    String name = scanner.nextLine();
                    if (name.trim().isEmpty()) {
                        printError("Ten danh muc khong duoc de trong.");
                        break;
                    }
                    if (!confirm("Ban co muon them danh muc \"" + name + "\" khong? (y/n): ")) {
                        printInfo("Da huy them danh muc.");
                        break;
                    }
                    Category category = categoryService.add(name);
                    printSuccess("Da them danh muc: " + category.getName());
                }
                case "4" -> {
                    System.out.print("Nhap ma danh muc can cap nhat: ");
                    String categoryId = scanner.nextLine();
                    Category category = categoryService.findById(categoryId);
                    if (category == null) {
                        printError("Khong tim thay danh muc.");
                        break;
                    }

                    System.out.print("Ten moi (Enter de giu \"" + category.getName() + "\"): ");
                    String newName = scanner.nextLine();
                    if (newName.trim().isEmpty()) {
                        newName = category.getName();
                    }
                    if (categoryService.update(categoryId, newName)) {
                        printSuccess("Cap nhat danh muc thanh cong.");
                    } else {
                        printError("Cap nhat that bai.");
                    }
                }
                case "5" -> {
                    System.out.print("Nhap ma danh muc can xoa: ");
                    String categoryId = scanner.nextLine().trim();
                    Category category = categoryService.findById(categoryId);
                    if (category == null) {
                        printError("Khong tim thay danh muc.");
                        break;
                    }
                    if (!confirm("Ban co muon xoa danh muc \"" + category.getName() + "\" khong? (y/n): ")) {
                        printInfo("Da huy xoa danh muc.");
                        break;
                    }
                    if (categoryService.delete(categoryId)) {
                        printSuccess("Xoa danh muc thanh cong.");
                    } else {
                        printError("Xoa danh muc that bai vi van con sach thuoc danh muc nay.");
                    }
                }
                case "0" -> { return; }
                default -> System.out.println("Lua chon khong hop le.");
            }
        }
    }

    private void searchBooks() {
        System.out.print("Nhap tu khoa tim kiem: ");
        String keyword = scanner.nextLine();
        List<Book> books = bookService.search(keyword);
        if (books.isEmpty()) {
            System.out.println("Khong tim thay sach phu hop voi tu khoa \"" + keyword
                    + "\" trong he thong thu vien.");
            return;
        }
        for (Book book : books) {
            printBook(book);
        }
    }

    private void borrowBook(Member member) {
        System.out.print("Nhap ma sach: ");
        String bookId = scanner.nextLine();
        BorrowRecord record = borrowService.borrowBook(member, bookId);
        if (record == null) {
            System.out.println("Muon sach that bai.");
            return;
        }
        System.out.println("Muon sach thanh cong. Ma phieu: " + record.getId());
    }

    private void showHistory(Member member) {
        List<BorrowRecord> history = borrowService.getHistory(member.getId());
        List<PendingRequest> waitingForPickup = bookService.getPendingRequests(member);
        if (history.isEmpty() && waitingForPickup.isEmpty()) {
            System.out.println("Chua co lich su.");
            return;
        }
        for (BorrowRecord record : history) {
            Book book = bookService.findById(record.getBookId());
            String bookDetails = book == null
                    ? "Khong tim thay sach (" + record.getBookId() + ")"
                    : book.getTitle() + " | Ma sach: " + book.getId();
            System.out.println(record.getId() + " | Sach: " + bookDetails + " | Ngay muon: " + record.getBorrowDate()
                    + " | Han tra: " + record.getDueDate() + " | Da tra: " + record.isReturned() + " | Phat: " + record.getFine());
        }
        for (PendingRequest request : waitingForPickup) {
            System.out.println(request.getId() + " | Trang thai: Cho nhan sach | Han nhan: "
                    + request.getRequestDate().plusDays(3));
            for (String bookId : request.getBookIds()) {
                Book book = bookService.findById(bookId);
                String bookDetails = book == null
                        ? "Khong tim thay sach (" + bookId + ")"
                        : book.getTitle() + " | Ma sach: " + book.getId();
                System.out.println("  Sach: " + bookDetails);
            }
        }
    }

    private void showNotifications() {
        for (Notification notification : DataStore.NOTIFICATIONS) {
            System.out.println(notification.getId() + " | " + notification.getTitle() + " | " + notification.getContent());
        }
    }

    private void manageBooksToReturn(Member member) {
        List<BorrowRecord> records = new ArrayList<>(borrowService.getBooksToReturnForMember(member.getId()));
        for (BorrowRecord record : borrowService.getHistory(member.getId())) {
            if (record.getFine() > 0 && !record.isFinePaid() && !records.contains(record)) {
                records.add(record);
            }
        }
        if (records.isEmpty()) {
            System.out.println("Khong co sach can tra.");
            return;
        }
        for (BorrowRecord record : records) {
            if (record.getDueDate().isBefore(LocalDate.now()) && !record.isFinePaid()
                    && !record.isDemoFineOnly()) {
                record.setFine(5000);
                member.setBlocked(true);
            }
        }
        while (true) {
            List<BorrowRecord> unpaidFineRecords = new ArrayList<>();
            for (BorrowRecord record : records) {
                if (record.getDueDate().isBefore(LocalDate.now()) && !record.isFinePaid()) {
                    unpaidFineRecords.add(record);
                }
            }
            printHeader("THONG TIN SACH CAN TRA");
            System.out.printf("%-5s %-12s %-35s %-20s %-15s%n",
                    "STT", "ID phieu", "Ten sach", "Han tra", "Trang thai");
            for (int i = 0; i < records.size(); i++) {
                BorrowRecord record = records.get(i);
                Book book = bookService.findById(record.getBookId());
                String title = book == null ? "Khong tim thay sach" : book.getTitle();
                String status = record.isReturned()
                        ? "Da tra - con phat"
                        : record.getDueDate().isBefore(LocalDate.now()) ? "QUA HAN" : "Dang muon";
                System.out.printf("%-5d %-12s %-35s %-20s %-15s%n",
                        i + 1, record.getId(), title, record.getDueDate(), status);
            }
            System.out.println("1. Xem chi tiet phieu muon");
            if (!unpaidFineRecords.isEmpty()) {
                System.out.println("2. Thanh toan tien phat");
            }
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            String choice = scanner.nextLine();
            if (choice.equals("0")) {
                return;
            }
            if (!choice.equals("1")) {
                if (choice.equals("2") && !unpaidFineRecords.isEmpty()) {
                    System.out.println("Danh sach phieu muon can thanh toan phat:");
                    for (BorrowRecord record : unpaidFineRecords) {
                        System.out.println(record.getId() + " | Han tra: " + record.getDueDate());
                    }
                    System.out.print("Nhap ID phieu muon can thanh toan: ");
                    String paymentRecordId = scanner.nextLine().trim();
                    BorrowRecord paymentRecord = null;
                    for (BorrowRecord record : unpaidFineRecords) {
                        if (record.getId().equalsIgnoreCase(paymentRecordId)) {
                            paymentRecord = record;
                            break;
                        }
                    }
                    if (paymentRecord == null) {
                        printError("Khong tim thay phieu muon can thanh toan.");
                    } else {
                        payFineFlow(member, paymentRecord);
                        if (paymentRecord.isFinePaid()) {
                            records.remove(paymentRecord);
                        }
                    }
                    continue;
                }
                printError("Lua chon khong hop le.");
                continue;
            }

            System.out.print("Nhap ID phieu muon: ");
            String borrowId = scanner.nextLine().trim();
            BorrowRecord record = null;
            for (BorrowRecord item : records) {
                if (item.getId().equalsIgnoreCase(borrowId)) {
                    record = item;
                    break;
                }
            }
            if (record == null) {
                printError("Khong tim thay phieu muon trong danh sach sach can tra.");
                continue;
            }
            showBorrowRecordDetails(member, record);
            if (record.isReturned() && record.isFinePaid()) {
                records.remove(record);
            }
        }
    }

    private void showBorrowRecordDetails(Member member, BorrowRecord record) {
        Book book = bookService.findById(record.getBookId());
        long daysUntilDue = java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), record.getDueDate());
        printHeader("CHI TIET PHIEU MUON " + record.getId());
        System.out.printf("%-5s %-10s %-35s %-25s %-10s %-25s%n",
                "STT", "ID sach", "Ten sach", "Nha xuat ban", "So luong", "Han tra");
        System.out.printf("%-5d %-10s %-35s %-25s %-10d %-25s%n",
                1,
                record.getBookId(),
                book == null ? "Khong tim thay sach" : book.getTitle(),
                book == null ? "Khong ro" : book.getPublisher(),
                1,
                record.getDueDate());
        if (daysUntilDue >= 0) {
            System.out.println("Con " + daysUntilDue + " ngay nua den han tra.");
        } else {
            System.out.println("QUA HAN " + Math.abs(daysUntilDue) + " ngay.");
        }

        if (record.getDueDate().isBefore(LocalDate.now()) && !record.isFinePaid()) {
            System.out.println("Phieu muon nay da qua han.");
            System.out.println("1. Thanh toan tien phat");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            String choice = scanner.nextLine();
            if (choice.equals("1")) {
                payFineFlow(member, record);
            } else if (!choice.equals("0")) {
                printError("Lua chon khong hop le.");
            }
        } else if (record.isFinePaid()) {
            printInfo("Phieu muon nay da thanh toan tien phat.");
        }
    }

    private void payFineFlow(Member member, BorrowRecord record) {
        double amount = 5000;
        Book book = bookService.findById(record.getBookId());
        printHeader("BIEU MAU THANH TOAN TIEN PHAT");
        System.out.println("ID phieu muon: " + record.getId());
        System.out.println("Danh sach sach muon:");
        System.out.println("STT | ID | Ten sach | Nha xuat ban | So luong");
        System.out.println("1 | " + record.getBookId() + " | "
                + (book == null ? "Khong tim thay sach" : book.getTitle()) + " | "
                + (book == null ? "Khong ro" : book.getPublisher()) + " | 1");
        System.out.println("Ly do thanh toan: Sach muon qua han.");
        System.out.println("Phi thanh toan: " + String.format("%.0f", amount) + " VND");

        while (true) {
            System.out.print("Xac nhan thong tin thanh toan? (y/n): ");
            String confirmation = scanner.nextLine().trim();
            if (confirmation.equalsIgnoreCase("n")) {
                printInfo("Da huy thanh toan.");
                return;
            }
            if (!confirmation.equalsIgnoreCase("y")) {
                printError("Vui long nhap y hoac n.");
                continue;
            }
            break;
        }

        System.out.println("\n========== QR GIA LAP ==========");
        System.out.println("|  []  []  []  []  []  []  []  |");
        System.out.println("|  []  []  []  []  []  []  []  |");
        System.out.println("================================");
        System.out.println("So tien can thanh toan: " + String.format("%.0f", amount) + " VND");
        System.out.println("1. Gia lap thanh toan thanh cong");
        System.out.println("2. Gia lap thanh toan that bai");
        System.out.print("Chon: ");
        String paymentChoice = scanner.nextLine();
        if (!paymentChoice.equals("1") && !paymentChoice.equals("2")) {
            printError("Lua chon thanh toan khong hop le.");
            return;
        }

        PaymentTransaction transaction = paymentService.simulateFinePayment(
                member.getId(), record.getId(), paymentChoice.equals("1"));
        if (!transaction.isSuccess()) {
            printError("Giao dich that bai.");
            return;
        }
        System.out.println("\n========== BIEN LAI ==========");
        System.out.println("Ma giao dich: " + transaction.getId());
        System.out.println("So tien: " + String.format("%.0f", transaction.getAmount()) + " VND");
        System.out.println("Noi dung: Thanh toan tien phat thanh cong");
        System.out.println("Thoi gian: " + transaction.getCreatedAt());
        System.out.println("==============================");
    }

    private void manageBookFlow() {
        while (true) {
            printHeader("QUAN LY SACH");
            System.out.println("1. Tim kiem sach");
            System.out.println("2. Them sach");
            System.out.println("3. Xem chi tiet sach");
            System.out.println("4. Cap nhat thong tin sach");
            System.out.println("5. Xoa sach");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> searchBooks();
                case "2" -> addBookFlow();
                case "3" -> viewBookDetailFlow();
                case "4" -> updateBookFlow();
                case "5" -> deleteBookFlow();
                case "0" -> { return; }
                default -> printError("Lua chon khong hop le.");
            }
        }
    }

    private void viewBookDetailFlow() {
        System.out.print("Nhap ma sach: ");
        String bookId = scanner.nextLine();
        Book book = bookService.findById(bookId);
        if (book == null) {
            printError("Khong tim thay sach.");
            return;
        }
        printBookDetail(book);
    }

    private void updateBookFlow() {
        System.out.print("Nhap ma sach can cap nhat: ");
        String bookId = scanner.nextLine();
        Book current = bookService.findById(bookId);
        if (current == null) {
            printError("Khong tim thay sach.");
            return;
        }

        System.out.print("Ten sach moi (bam Enter de giu \"" + current.getTitle() + "\"): ");
        String title = scanner.nextLine();
        if (title.trim().isEmpty()) title = current.getTitle();

        System.out.print("Tac gia moi (bam Enter de giu \"" + current.getAuthor() + "\"): ");
        String author = scanner.nextLine();
        if (author.trim().isEmpty()) author = current.getAuthor();

        System.out.print("Nha xuat ban moi (bam Enter de giu \"" + current.getPublisher() + "\"): ");
        String publisher = scanner.nextLine();
        if (publisher.trim().isEmpty()) publisher = current.getPublisher();

        System.out.print("Ma danh muc moi (bam Enter de giu \"" + current.getCategoryId() + "\"): ");
        String categoryId = scanner.nextLine();
        if (categoryId.trim().isEmpty()) categoryId = current.getCategoryId();

        System.out.print("So luong moi (bam Enter de giu " + current.getQuantity() + "): ");
        String quantityInput = scanner.nextLine();
        int quantity = current.getQuantity();
        if (!quantityInput.trim().isEmpty()) {
            try {
                quantity = Integer.parseInt(quantityInput);
            } catch (NumberFormatException e) {
                printError("So luong khong hop le.");
                return;
            }
        }

        Book updated = bookService.updateBook(bookId, title, author, publisher, categoryId, quantity);
        if (updated == null) {
            printError("Cap nhat sach that bai.");
            return;
        }
        printSuccess("Cap nhat sach thanh cong.");
        printBookDetail(updated);
    }

    private void deleteBookFlow() {
        System.out.print("Nhap ma sach can xoa: ");
        String bookId = scanner.nextLine().trim();
        Book book = bookService.findById(bookId);
        if (book == null) {
            printError("Khong tim thay sach.");
            return;
        }
        System.out.print("Ban co muon xoa sach \"" + book.getTitle() + "\" khong? (y/n): ");
        String confirmation = scanner.nextLine().trim();
        if (!confirmation.equalsIgnoreCase("y")) {
            printInfo("Da huy xoa sach.");
            return;
        }
        if (bookService.deleteBook(bookId)) {
            printSuccess("Xoa sach thanh cong.");
            return;
        }
        printError("Khong the xoa sach vi sach dang co phieu muon chua tra.");
    }

    private void printBookDetail(Book book) {
        System.out.println("\n=== THONG TIN CHI TIET SACH ===");
        System.out.println("Ma sach: " + book.getId());
        System.out.println("Ten sach: " + book.getTitle());
        System.out.println("Tac gia: " + book.getAuthor());
        System.out.println("Nha xuat ban: " + book.getPublisher());
        System.out.println("Ma danh muc: " + book.getCategoryId());
        System.out.println("So luong: " + book.getQuantity());
        System.out.println("===============================");
    }

    private void addBookFlow() {
        System.out.print("Ten sach: ");
        String title = scanner.nextLine();
        System.out.print("Tac gia: ");
        String author = scanner.nextLine();
        System.out.print("Nha xuat ban: ");
        String publisher = scanner.nextLine();
        System.out.println("Danh muc hien co:");
        for (Category category : DataStore.CATEGORIES) {
            System.out.println(category.getId() + " - " + category.getName());
        }
        System.out.print("Ma danh muc: ");
        String categoryId = scanner.nextLine();
        System.out.print("So luong: ");
        int quantity = Integer.parseInt(scanner.nextLine());
        Book book = bookService.addBook(title, author, publisher, categoryId, quantity);
        printSuccess("Da them sach: " + book.getId());
        printBookDetail(book);
    }

    private void approveMemberFlow() {
        List<Member> pending = memberService.getPendingMembers();
        if (pending.isEmpty()) {
            System.out.println("Khong co hoi vien cho duyet.");
            return;
        }
        for (Member member : pending) {
            System.out.println(member.getId() + " | " + member.getFullName() + " | " + member.getUsername());
        }
        System.out.print("Nhap ma hoi vien can duyet: ");
        String memberId = scanner.nextLine().trim();
        Member selectedMember = memberService.findById(memberId);
        if (selectedMember == null || selectedMember.isApproved()) {
            printError("Khong tim thay hoi vien cho duyet.");
            return;
        }
        if (!confirm("Ban co muon duyet hoi vien " + selectedMember.getFullName() + " khong? (y/n): ")) {
            printInfo("Da huy duyet hoi vien.");
            return;
        }
        if (memberService.approveMemberAndEnsureAccount(memberId)) {
            System.out.println("Da duyet hoi vien va tao tai khoan thanh cong.");
        } else {
            System.out.println("Khong tim thay hoi vien.");
        }
    }

    private void approveBorrowRequestFlow() {
        while (true) {
            printHeader("XU LY MUON SACH");
            System.out.println("1. Xem danh sach yeu cau muon");
            System.out.println("2. Tim yeu cau theo ID");
            System.out.println("3. Duyet yeu cau muon sach");
            System.out.println("4. Tu choi yeu cau muon sach");
            System.out.println("5. Them phieu muon truc tiep");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> listPendingRequests();
                case "2" -> searchPendingRequestById();
                case "3" -> approvePendingRequest();
                case "4" -> rejectPendingRequest();
                case "5" -> createBorrowRecordDirectly();
                case "0" -> { return; }
                default -> printError("Lua chon khong hop le.");
            }
        }
    }

    private void listPendingRequests() {
        List<PendingRequest> pending = bookService.getPendingRequests();
        if (pending.isEmpty()) {
            printInfo("Danh sach trong.");
            return;
        }
        for (PendingRequest request : pending) {
            System.out.println(request.getId() + " | Member: " + request.getMemberId() + " | Book count: " + request.getBookIds().size());
        }
    }

    private void searchPendingRequestById() {
        System.out.print("Nhap ma yeu cau: ");
        String requestId = scanner.nextLine();
        PendingRequest request = bookService.findPendingRequestById(requestId);
        if (request == null) {
            printError("Khong tim thay yeu cau.");
            return;
        }
        System.out.println(request.getId() + " | Member: " + request.getMemberId() + " | Book IDs: " + request.getBookIds());
    }

    private void approvePendingRequest() {
        System.out.print("Nhap ma yeu cau can duyet: ");
        String requestId = scanner.nextLine().trim();
        PendingRequest pendingRequest = bookService.findPendingRequestById(requestId);
        if (pendingRequest == null || pendingRequest.isApproved()) {
            printError("Khong tim thay yeu cau dang cho duyet.");
            return;
        }
        if (!confirm("Ban co muon duyet yeu cau muon sach " + pendingRequest.getId() + " khong? (y/n): ")) {
            printInfo("Da huy duyet yeu cau muon sach.");
            return;
        }
        PendingRequest approved = bookService.approveBorrowRequest(pendingRequest);
        if (approved == null) {
            printError("Khong tim thay yeu cau.");
            return;
        }

        printSuccess("Da duyet yeu cau muon sach.");
    }

    private void rejectPendingRequest() {
        System.out.print("Nhap ma yeu cau can tu choi: ");
        PendingRequest request = bookService.findPendingRequestById(scanner.nextLine().trim());
        if (request == null || request.isApproved()) {
            printError("Khong tim thay yeu cau dang cho xu ly.");
            return;
        }
        if (!confirm("Ban co muon tu choi yeu cau " + request.getId() + " khong? (y/n): ")) {
            printInfo("Da huy tu choi yeu cau.");
            return;
        }
        if (bookService.rejectBorrowRequest(request)) {
            printSuccess("Da tu choi yeu cau va hoan lai so luong sach.");
        } else {
            printError("Tu choi yeu cau that bai.");
        }
    }

    private void createBorrowRecordDirectly() {
        System.out.print("Nhap ID hoi vien: ");
        String memberId = scanner.nextLine().trim();
        System.out.print("Nhap ID sach: ");
        String bookId = scanner.nextLine().trim();

        Member member = memberService.findById(memberId);
        Book book = bookService.findById(bookId);
        String failureReason = borrowService.getDirectBorrowFailureReason(member, book);
        if (failureReason != null) {
            printError("Lap phieu muon that bai vi " + failureReason + ".");
            return;
        }
        BorrowRecord record = borrowService.createBorrowRecordDirectly(member, book);
        if (record == null) {
            printError("Lap phieu muon that bai do trang thai hoi vien hoac sach vua thay doi.");
            return;
        }
        printSuccess("Da lap phieu muon: " + record.getId());
    }

    private Role chooseRole() {
        while (true) {
            System.out.println("Chon vai tro:");
            System.out.println("1. Hoi vien");
            System.out.println("2. Thu thu");
            System.out.print("Lua chon: ");
            String choice = scanner.nextLine();
            if ("1".equals(choice)) {
                return Role.MEMBER;
            }
            if ("2".equals(choice)) {
                return Role.LIBRARIAN;
            }
            System.out.println("Vai tro khong hop le.");
        }
    }

    private void returnBookFlow() {
        while (true) {
            printHeader("XU LY TRA SACH");
            System.out.println("1. Tim phieu muon theo ID");
            System.out.println("2. Chon phieu muon trong danh sach");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            String choice = scanner.nextLine().trim();
            if (choice.equals("0")) {
                return;
            }
            if (choice.equals("1")) {
                System.out.print("Nhap ID phieu muon: ");
                BorrowRecord record = borrowService.findById(scanner.nextLine().trim());
                if (record == null) {
                    printError("Khong tim thay phieu muon.");
                    continue;
                }
                processReturnRecord(record);
            } else if (choice.equals("2")) {
                List<BorrowRecord> activeRecords = new ArrayList<>();
                for (BorrowRecord record : borrowService.getAllBorrowRecords()) {
                    if (!record.isReturned()) {
                        activeRecords.add(record);
                    }
                }
                if (activeRecords.isEmpty()) {
                    printInfo("Khong co phieu muon nao can xu ly tra sach.");
                    continue;
                }
                System.out.println("Danh sach phieu muon dang chua tra:");
                for (BorrowRecord record : activeRecords) {
                    Member borrower = memberService.findById(record.getMemberId());
                    Book book = bookService.findById(record.getBookId());
                    System.out.println(record.getId() + " | "
                            + (book == null ? record.getBookId() : book.getTitle())
                            + " | " + record.getMemberId() + " - "
                            + (borrower == null ? "Khong ro" : borrower.getFullName()));
                }
                System.out.print("Nhap ID phieu muon can xu ly: ");
                String borrowId = scanner.nextLine().trim();
                BorrowRecord selected = borrowService.findById(borrowId);
                if (selected == null || selected.isReturned()) {
                    printError("Phieu muon khong ton tai trong danh sach can tra.");
                    continue;
                }
                processReturnRecord(selected);
            } else {
                printError("Lua chon khong hop le.");
            }
        }
    }

    private void processReturnRecord(BorrowRecord record) {
        printBorrowRecordDetails(record);
        if (record.isReturned()) {
            printError("Phieu muon nay da duoc tra.");
            return;
        }
        System.out.print("Xac nhan tra sach? (y/n): ");
        if (!scanner.nextLine().trim().equalsIgnoreCase("y")) {
            printInfo("Da huy xu ly tra sach.");
            return;
        }
        BorrowRecord returned = borrowService.returnBook(record);
        if (returned == null) {
            printError("Khong xu ly duoc phieu tra.");
            return;
        }
        Member borrower = memberService.findById(returned.getMemberId());
        if (borrower != null) {
            borrower.setBlocked(borrowService.hasUnpaidFine(borrower.getId()));
        }
        printSuccess("Da tra sach thanh cong. Tien phat: " + returned.getFine());
    }

    private void printBorrowRecordDetails(BorrowRecord record) {
        Member borrower = memberService.findById(record.getMemberId());
        Book book = bookService.findById(record.getBookId());
        System.out.println("\n=== THONG TIN PHIEU MUON ===");
        System.out.println("ID phieu muon: " + record.getId());
        System.out.println("ID hoi vien: " + record.getMemberId());
        System.out.println("Ho ten: " + (borrower == null ? "Khong ro" : borrower.getFullName()));
        System.out.println("Username: " + (borrower == null ? "Khong ro" : borrower.getUsername()));
        System.out.println("Danh sach sach muon:");
        System.out.println("1. " + record.getBookId() + " | "
                + (book == null ? "Khong tim thay sach" : book.getTitle())
                + " | NXB: " + (book == null ? "Khong ro" : book.getPublisher()));
        System.out.println("Ngay muon: " + record.getBorrowDate());
        System.out.println("Han tra: " + record.getDueDate());
        System.out.println("Phi phat: " + (record.getFine() > 0
                ? record.getFine() : fineService.calculateFine(record)));
        System.out.println("Trang thai: " + (record.isReturned() ? "Da tra" : "Chua tra"));
    }

    private void showOverdue() {
        List<BorrowRecord> overdue = borrowService.getOverdue();
        if (overdue.isEmpty()) {
            System.out.println("Khong co sach qua han.");
            return;
        }
        for (BorrowRecord record : overdue) {
            System.out.println(record.getId() + " | Member: " + record.getMemberId() + " | Book: " + record.getBookId()
                    + " | Han tra: " + record.getDueDate() + " | Phat: " + fineService.calculateFine(record));
        }
    }

    private void showAllBorrowRecords() {
        while (true) {
            printHeader("DANH SACH MUON - TRA");
            System.out.println("1. Xem tat ca phieu muon");
            System.out.println("2. Tim theo ID phieu muon");
            System.out.println("3. Xem chi tiet phieu muon");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> {
                    List<BorrowRecord> all = borrowService.getAllBorrowRecords();
                    if (all.isEmpty()) {
                        printInfo("Danh sach trong.");
                        break;
                    }
                    for (BorrowRecord record : all) {
                        Member borrower = memberService.findById(record.getMemberId());
                        Book book = bookService.findById(record.getBookId());
                        System.out.println(record.getId() + " | Hoi vien: " + record.getMemberId()
                                + " - " + (borrower == null ? "Khong ro" : borrower.getFullName())
                                + " (" + (borrower == null ? "Khong ro" : borrower.getUsername()) + ")"
                                + " | Sach: " + record.getBookId()
                                + " - " + (book == null ? "Khong ro" : book.getTitle())
                                + " | Han tra: " + record.getDueDate()
                                + " | Da tra: " + record.isReturned());
                    }
                }
                case "2" -> {
                    System.out.print("Nhap ID phieu muon: ");
                    String borrowId = scanner.nextLine();
                    BorrowRecord record = borrowService.findById(borrowId);
                    if (record == null) {
                        printError("Khong tim thay phieu muon.");
                    } else {
                        printBorrowRecordDetails(record);
                    }
                }
                case "3" -> {
                    System.out.print("Nhap ID phieu muon: ");
                    String borrowId = scanner.nextLine();
                    BorrowRecord record = borrowService.findById(borrowId);
                    if (record == null) {
                        printError("Khong tim thay phieu muon.");
                        break;
                    }
                    printBorrowRecordDetails(record);
                    System.out.println("Da thanh toan phat: " + record.isFinePaid());
                }
                case "0" -> {
                    return;
                }
                default -> printError("Lua chon khong hop le.");
            }
        }
    }

    private void postNotification() {
        System.out.print("Tieu de: ");
        String title = scanner.nextLine();
        System.out.print("Noi dung: ");
        String content = scanner.nextLine();
        Notification notification = notificationService.post(title, content);
        System.out.println("Da dang thong bao: " + notification.getId());
    }

    private void printBook(Book book) {
        System.out.println(book.getId() + " | " + book.getTitle() + " | " + book.getAuthor()
                + " | " + book.getPublisher() + " | So luong: " + book.getQuantity());
    }
}