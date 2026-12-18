import java.time.LocalDate;

public class AuthService {
    public User login(String username, String password, Role role) {
        Account account = findAccount(username, role);
        if (account == null || !account.isActive() || !account.getPassword().equals(password)) {
            return null;
        }

        if (account.getRole() == Role.LIBRARIAN) {
            for (Librarian librarian : DataStore.LIBRARIANS) {
                if (librarian.getId().equals(account.getOwnerId())) {
                    return librarian;
                }
            }
        } else {
            for (Member member : DataStore.MEMBERS) {
                if (member.getId().equals(account.getOwnerId()) && member.isApproved()) {
                    return member;
                }
            }
        }
        return null;
    }

    public User login(String username, String password) {
        Account account = findAccountByUsername(username);
        if (account == null || !account.isActive() || !account.getPassword().equals(password)) {
            return null;
        }

        if (account.getRole() == Role.LIBRARIAN) {
            for (Librarian librarian : DataStore.LIBRARIANS) {
                if (librarian.getId().equals(account.getOwnerId())) {
                    return librarian;
                }
            }
        } else {
            for (Member member : DataStore.MEMBERS) {
                if (member.getId().equals(account.getOwnerId()) && member.isApproved()) {
                    return member;
                }
            }
        }
        return null;
    }

    public User register(String fullName, String username, String password, Role role) {
        if (role == Role.LIBRARIAN) {
            return null;
        }

        if (findAccount(username, role) != null) {
            return null;
        }

        Member member = new Member(DataStore.nextMemberId(), fullName, username, password, false);
        DataStore.MEMBERS.add(member);
        DataStore.ACCOUNTS.add(new Account(username, password, role, false, member.getId()));
        DataStore.PENDING_REQUESTS.add(new PendingRequest(DataStore.nextPendingRequestId(), member.getId(), LocalDate.now()));
        return member;
    }

    public boolean approveAccount(String ownerId) {
        for (Account account : DataStore.ACCOUNTS) {
            if (account.getOwnerId().equals(ownerId)) {
                account.setActive(true);
                return true;
            }
        }
        return false;
    }

    public boolean ensureAccountExists(String ownerId, Role role, String username, String password) {
        for (Account account : DataStore.ACCOUNTS) {
            if (account.getOwnerId().equals(ownerId)) {
                account.setActive(true);
                return true;
            }
        }
        DataStore.ACCOUNTS.add(new Account(username, password, role, true, ownerId));
        return true;
    }

    private Account findAccount(String username, Role role) {
        for (Account account : DataStore.ACCOUNTS) {
            if (account.getUsername().equals(username) && account.getRole() == role) {
                return account;
            }
        }
        return null;
    }

    private Account findAccountByUsername(String username) {
        for (Account account : DataStore.ACCOUNTS) {
            if (account.getUsername().equals(username)) {
                return account;
            }
        }
        return null;
    }
}