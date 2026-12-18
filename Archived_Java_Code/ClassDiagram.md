# Detailed Class Diagram — Library System

Sơ đồ dưới đây được xây dựng theo quy trình DCD:

1. Xác định các software classes và mối quan hệ trong Domain Model.
2. Vẽ ba ngăn class: tên class, attributes, methods.
3. Chuyển các phương thức được tìm thấy trong collaboration diagrams sang các class tương ứng.
4. Ghi đầy đủ kiểu dữ liệu cho attributes, method parameters và method return values.
5. Thêm visibility (`+`, `-`, `#`) và multiplicity/role name cho quan hệ giữa hai class.

```mermaid
classDiagram
    direction LR

    %% ===================== DOMAIN CLASSES =====================
    class User {
        <<abstract>>
        -String id
        -String fullName
        -String dateOfBirth
        -String address
        -String contactInfo
        -String username
        -String password
        -Role role
        #User(id: String, fullName: String, dateOfBirth: String, address: String, contactInfo: String, username: String, password: String, role: Role)
        +getId() String
        +getFullName() String
        +setFullName(fullName: String) void
        +getDateOfBirth() String
        +setDateOfBirth(dateOfBirth: String) void
        +getAddress() String
        +setAddress(address: String) void
        +getContactInfo() String
        +setContactInfo(contactInfo: String) void
        +getUsername() String
        +setUsername(username: String) void
        +getPassword() String
        +setPassword(password: String) void
        +getRole() Role
    }

    class Member {
        -String accountInfo
        -boolean approved
        -boolean blocked
        +Member(id: String, fullName: String, username: String, password: String, approved: boolean)
        +Member(id: String, fullName: String, dateOfBirth: String, address: String, contactInfo: String, username: String, password: String, approved: boolean)
        +isApproved() boolean
        +setApproved(approved: boolean) void
        +isBlocked() boolean
        +setBlocked(blocked: boolean) void
        +getAccountInfo() String
        +setAccountInfo(accountInfo: String) void
    }

    class Librarian {
        +Librarian(id: String, fullName: String, username: String, password: String)
        +Librarian(id: String, fullName: String, dateOfBirth: String, address: String, contactInfo: String, username: String, password: String)
    }

    class Role {
        <<enumeration>>
        MEMBER
        LIBRARIAN
    }

    class Account {
        -String username
        -String password
        -Role role
        -boolean active
        -String ownerId
        +Account(username: String, password: String, role: Role, active: boolean, ownerId: String)
        +getUsername() String
        +setUsername(username: String) void
        +getPassword() String
        +setPassword(password: String) void
        +getRole() Role
        +isActive() boolean
        +setActive(active: boolean) void
        +getOwnerId() String
    }

    class Category {
        -String id
        -String name
        +Category(id: String, name: String)
        +getId() String
        +getName() String
        +setName(name: String) void
    }

    class Book {
        -String id
        -String title
        -String author
        -String publisher
        -String categoryId
        -int quantity
        +Book(id: String, title: String, author: String, publisher: String, categoryId: String, quantity: int)
        +getId() String
        +getTitle() String
        +getAuthor() String
        +getPublisher() String
        +getCategoryId() String
        +getQuantity() int
        +setTitle(title: String) void
        +setAuthor(author: String) void
        +setPublisher(publisher: String) void
        +setCategoryId(categoryId: String) void
        +setQuantity(quantity: int) void
    }

    class BorrowRecord {
        -String id
        -String memberId
        -String bookId
        -LocalDate borrowDate
        -LocalDate dueDate
        -LocalDate returnDate
        -double fine
        -boolean finePaid
        -boolean demoFineOnly
        +BorrowRecord(id: String, memberId: String, bookId: String, borrowDate: LocalDate, dueDate: LocalDate)
        +getId() String
        +getMemberId() String
        +getBookId() String
        +getBorrowDate() LocalDate
        +getDueDate() LocalDate
        +getReturnDate() LocalDate
        +setReturnDate(returnDate: LocalDate) void
        +getFine() double
        +setFine(fine: double) void
        +isFinePaid() boolean
        +setFinePaid(finePaid: boolean) void
        +isDemoFineOnly() boolean
        +setDemoFineOnly(demoFineOnly: boolean) void
        +isReturned() boolean
    }

    class PendingRequest {
        -String id
        -RequestType requestType
        -String memberId
        -String userId
        -List~String~ bookIds
        -LocalDate requestDate
        -boolean approved
        -LocalDate approvalDate
        +PendingRequest(id: String, memberId: String, bookIds: List~String~, requestDate: LocalDate)
        +PendingRequest(id: String, userId: String, requestDate: LocalDate)
        +PendingRequest(id: String, requestType: RequestType, memberId: String, userId: String, bookIds: List~String~, requestDate: LocalDate)
        +getId() String
        +getRequestType() RequestType
        +getMemberId() String
        +getUserId() String
        +getBookIds() List~String~
        +getRequestDate() LocalDate
        +isApproved() boolean
        +getApprovalDate() LocalDate
        +setApproved(approved: boolean) void
        +setApprovalDate(approvalDate: LocalDate) void
    }

    class RequestType {
        <<enumeration>>
        BORROW
        MEMBER_REGISTRATION
    }

    class Notification {
        -String id
        -String title
        -String content
        -LocalDateTime createdAt
        +Notification(id: String, title: String, content: String)
        +getId() String
        +getTitle() String
        +getContent() String
        +getCreatedAt() LocalDateTime
    }

    class PaymentTransaction {
        -String id
        -String borrowRecordId
        -String memberId
        -double amount
        -boolean success
        -String message
        -LocalDateTime createdAt
        +PaymentTransaction(id: String, borrowRecordId: String, memberId: String, amount: double, success: boolean, message: String)
        +getId() String
        +getBorrowRecordId() String
        +getMemberId() String
        +getAmount() double
        +isSuccess() boolean
        +getMessage() String
        +getCreatedAt() LocalDateTime
    }

    %% ===================== DATASTORE =====================
    class DataStore {
        <<singleton>>
        +List~Category~ CATEGORIES
        +List~Book~ BOOKS
        +List~Member~ MEMBERS
        +List~Librarian~ LIBRARIANS
        +List~Account~ ACCOUNTS
        +List~BorrowRecord~ BORROW_RECORDS
        +List~Notification~ NOTIFICATIONS
        +List~PendingRequest~ PENDING_REQUESTS
        +List~PaymentTransaction~ PAYMENTS
        -DataStore INSTANCE
        -int categorySeq
        -int bookSeq
        -int memberSeq
        -int librarianSeq
        -int borrowSeq
        -int notificationSeq
        -int pendingRequestSeq
        -int paymentSeq
        -DataStore()
        +getInstance() DataStore
        +borrowRecords() List~BorrowRecord~
        +books() List~Book~
        +pendingRequests() List~PendingRequest~
        +nextBorrowRecordId() String
        +saveMember(member: Member) boolean
        +nextCategoryId() String
        +nextBookId() String
        +nextMemberId() String
        +nextLibrarianId() String
        +nextBorrowId() String
        +nextNotificationId() String
        +nextPendingRequestId() String
        +nextPaymentId() String
        +seed() void
    }

    %% ===================== SERVICE CLASSES =====================
    class AuthService {
        +login(username: String, password: String, role: Role) User
        +login(username: String, password: String) User
        +register(fullName: String, username: String, password: String, role: Role) User
        +approveAccount(ownerId: String) boolean
        +ensureAccountExists(ownerId: String, role: Role, username: String, password: String) boolean
        -findAccount(username: String, role: Role) Account
        -findAccountByUsername(username: String) Account
    }

    class MemberService {
        -DataStore dataStore
        +MemberService()
        +MemberService(dataStore: DataStore)
        +getAllMembers() List~Member~
        +getPendingMembers() List~Member~
        +getPendingRegistrationRequests() List~PendingRequest~
        +approveMember(memberId: String) boolean
        +approveMemberAndEnsureAccount(memberId: String) boolean
        +findById(memberId: String) Member
        +findByUsername(username: String) Member
        +usernameExists(username: String, excludeMemberId: String) boolean
        +updateMember(member: Member, choice: int, newValue: String) boolean
        +updateMember(memberId: String, fullName: String, username: String) boolean
        +resetMemberPassword(memberId: String, tempPassword: String) boolean
        +deleteMember(memberId: String) boolean
        +getDeleteMemberFailureReason(memberId: String) String
        -approveRegistrationRequest(member: Member) void
    }

    class CategoryService {
        +getAll() List~Category~
        +search(keyword: String) List~Category~
        +findById(categoryId: String) Category
        +add(name: String) Category
        +update(categoryId: String, newName: String) boolean
        +delete(categoryId: String) boolean
    }

    class BookService {
        -int MAX_BOOKS_PER_REQUEST
        -int PICKUP_WINDOW_DAYS
        -DataStore dataStore
        -Map cartsByMember
        +BookService()
        +BookService(dataStore: DataStore)
        +search(keyword: String) List~Book~
        +findById(id: String) Book
        +addBook(title: String, author: String, publisher: String, categoryId: String, quantity: int) Book
        +updateBook(bookId: String, title: String, author: String, publisher: String, categoryId: String, quantity: int) Book
        +deleteBook(bookId: String) boolean
        +hasBook(bookId: String) boolean
        +getCartItems(member: Member) List~Book~
        +addBookToCart(member: Member, book: Book) boolean
        +addBookToCart(member: Member, book: Book, quantity: int) boolean
        +removeBookFromCart(member: Member, book: Book) boolean
        +clearCart(member: Member) void
        +printBorrowCart(member: Member) void
        +createBorrowRequest(member: Member, requestedBooks: List~Book~) PendingRequest
        +getBorrowFailureReason(member: Member, requestedBooks: List~Book~) String
        +getPendingRequests() List~PendingRequest~
        +getPendingRequests(member: Member) List~PendingRequest~
        +findPendingRequestById(requestId: String) PendingRequest
        +approveBorrowRequest(request: PendingRequest) PendingRequest
        +rejectBorrowRequest(request: PendingRequest) boolean
        +searchBooks(member: Member, scanner: Scanner) void
        +requestBorrowBooks(member: Member, scanner: Scanner) void
        -getCart(member: Member) List~Book~
        -findPendingRequest(target: PendingRequest) PendingRequest
        -getBookStatus(book: Book) String
        -selectBookForCart(member: Member, searchResults: List~Book~, scanner: Scanner) void
        -checkoutCart(member: Member, scanner: Scanner) void
        -findBookInCart(input: String, cart: List~Book~) Book
        -countCopies(cart: List~Book~, bookId: String) int
        -hasUnreturnedBook(memberId: String) boolean
        -hasUnpaidFine(memberId: String) boolean
        -cleanupExpiredRequests() void
        -error(message: String) void
    }

    class BorrowService {
        -DataStore dataStore
        -BookService bookService
        -MemberService memberService
        +BorrowService()
        +BorrowService(dataStore: DataStore, bookService: BookService, memberService: MemberService)
        +getDirectBorrowFailureReason(member: Member, book: Book) String
        +createBorrowRecordDirectly(member: Member, book: Book) BorrowRecord
        +borrowBook(member: Member, bookId: String) BorrowRecord
        +borrowBook(member: Member, book: Book) BorrowRecord
        +returnBook(borrowId: String) BorrowRecord
        +returnBook(target: BorrowRecord) BorrowRecord
        +getHistory(memberId: String) List~BorrowRecord~
        +getBooksToReturnForMember(memberId: String) List~BorrowRecord~
        +getAllActiveBorrowRecords() List~BorrowRecord~
        +getOverdue() List~BorrowRecord~
        +getAllBorrowRecords() List~BorrowRecord~
        +findById(borrowId: String) BorrowRecord
        +hasUnreturnedBook(memberId: String) boolean
        +hasUnpaidFine(memberId: String) boolean
    }

    class FineService {
        +calculateFine(record: BorrowRecord) double
        +applyPenaltyIfNeeded(member: Member, record: BorrowRecord) void
        +getOverdueForMember(memberId: String) List~BorrowRecord~
    }

    class NotificationService {
        +post(title: String, content: String) Notification
    }

    class PaymentService {
        -double OVERDUE_FINE
        +payFine(memberId: String, borrowRecordId: String, amount: double) PaymentTransaction
        +simulateFinePayment(memberId: String, borrowRecordId: String, success: boolean) PaymentTransaction
    }

    %% ===================== APPLICATION CLASS =====================
    class LibrarySystem {
        -Scanner scanner
        -AuthService authService
        -BookService bookService
        -MemberService memberService
        -BorrowService borrowService
        -NotificationService notificationService
        -FineService fineService
        -CategoryService categoryService
        -PaymentService paymentService
        +run() void
        -loginFlow() void
        -recoverPasswordFlow() void
        -registerFlow() void
        -memberMenu(member: Member) void
        -librarianMenu(librarian: Librarian) void
        -manageMemberProfile(member: Member) void
        -manageMemberInfo(librarian: Librarian) void
        -manageCategory() void
        -manageBookFlow() void
        -manageBooksToReturn(member: Member) void
        -payFineFlow(member: Member, record: BorrowRecord) void
        -approveMemberFlow() void
        -approveBorrowRequestFlow() void
        -createBorrowRecordDirectly() void
        -returnBookFlow() void
        -processReturnRecord(record: BorrowRecord) void
        -showHistory(member: Member) void
        -showNotifications() void
        -showOverdue() void
        -showAllBorrowRecords() void
        -postNotification() void
        -confirm(prompt: String) boolean
    }

    class Main {
        +main(args: String[]) void
    }

    %% ===================== INHERITANCE =====================
    Member --|> User : is-a
    Librarian --|> User : is-a

    %% ===================== ASSOCIATIONS AND NAVIGABILITY =====================
    User "1" --> "1" Role : role
    Account "0..*" --> "1" Role : role
    Account "0..*" --> "1" User : ownerId 0..1
    PendingRequest "0..*" --> "1" RequestType : requestType

    Category "1" <-- "0..*" Book : belongs to
    Member "1" <-- "0..*" BorrowRecord : borrows
    Book "1" <-- "0..*" BorrowRecord : referenced by
    Member "1" <-- "0..*" PendingRequest : member/user
    Book "0..*" <-- "0..*" PendingRequest : requested bookIds
    BorrowRecord "1" <-- "0..*" PaymentTransaction : paid for
    Member "1" <-- "0..*" PaymentTransaction : pays

    DataStore "1" *-- "0..*" Category : categories
    DataStore "1" *-- "0..*" Book : books
    DataStore "1" *-- "0..*" Member : members
    DataStore "1" *-- "0..*" Librarian : librarians
    DataStore "1" *-- "0..*" Account : accounts
    DataStore "1" *-- "0..*" BorrowRecord : borrowRecords
    DataStore "1" *-- "0..*" Notification : notifications
    DataStore "1" *-- "0..*" PendingRequest : pendingRequests
    DataStore "1" *-- "0..*" PaymentTransaction : payments

    %% ===================== SERVICE ASSOCIATIONS =====================
    LibrarySystem "1" *-- "1" AuthService
    LibrarySystem "1" *-- "1" BookService
    LibrarySystem "1" *-- "1" MemberService
    LibrarySystem "1" *-- "1" BorrowService
    LibrarySystem "1" *-- "1" NotificationService
    LibrarySystem "1" *-- "1" FineService
    LibrarySystem "1" *-- "1" CategoryService
    LibrarySystem "1" *-- "1" PaymentService

    BookService "1" --> "1" DataStore : dataStore
    MemberService "1" --> "1" DataStore : dataStore
    BorrowService "1" --> "1" DataStore : dataStore
    BorrowService "1" --> "1" BookService : bookService
    BorrowService "1" --> "1" MemberService : memberService

    AuthService ..> Account : authenticate / manage
    AuthService ..> Member : register / login
    AuthService ..> PendingRequest : create member registration request
    MemberService ..> PendingRequest : approve registration request
    MemberService ..> Member : manage
    CategoryService ..> Category : manage
    CategoryService ..> Book : prevent category deletion
    BookService ..> Book : manage / cart / search
    BookService ..> Member : own cart
    BookService ..> PendingRequest : create / approve / reject
    BorrowService ..> BorrowRecord : create / return / query
    FineService ..> BorrowRecord : calculate fine
    FineService ..> Member : block when fined
    NotificationService ..> Notification : create
    PaymentService ..> BorrowRecord : update fine status
    PaymentService ..> PaymentTransaction : create
    PaymentService ..> Member : unblock / block

    Main ..> LibrarySystem : creates and runs
```

## Danh sách quan hệ chính

- `User` là abstract superclass; `Member` và `Librarian` kế thừa `User`.
- `LibrarySystem` quản lý các service bằng composition/association, mỗi service được khởi tạo trong hệ thống.
- `DataStore` là singleton chứa các collections của toàn bộ entities trong hệ thống.
- `PendingRequest` dùng chung cho hai loại yêu cầu: `BORROW` và `MEMBER_REGISTRATION`.
- `BorrowRecord` là liên kết nghiệp vụ giữa `Member` và `Book`, đồng thời có thể phát sinh `PaymentTransaction` khi thanh toán tiền phạt.
- Các thuộc tính `memberId`, `userId`, `bookId`, `categoryId` và `borrowRecordId` là foreign-key dạng `String`; quan hệ object được thể hiện bằng navigation và multiplicity trong diagram.
