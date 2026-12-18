import java.util.ArrayList;
import java.util.List;

public class MemberService {
    private final DataStore dataStore;

    public MemberService() {
        this(DataStore.getInstance());
    }

    public MemberService(DataStore dataStore) {
        this.dataStore = java.util.Objects.requireNonNull(dataStore);
    }

    public List<Member> getAllMembers() {
        return DataStore.MEMBERS;
    }

    public List<Member> getPendingMembers() {
        List<Member> result = new ArrayList<>();
        for (Member member : DataStore.MEMBERS) {
            if (!member.isApproved()) {
                result.add(member);
            }
        }
        return result;
    }

    public List<PendingRequest> getPendingRegistrationRequests() {
        List<PendingRequest> result = new ArrayList<>();
        for (PendingRequest request : dataStore.pendingRequests()) {
            if (request.getRequestType() == PendingRequest.RequestType.MEMBER_REGISTRATION
                    && !request.isApproved()) {
                result.add(request);
            }
        }
        return result;
    }

    public boolean approveMember(String memberId) {
        for (Member member : DataStore.MEMBERS) {
            if (member.getId().equalsIgnoreCase(memberId)) {
                member.setApproved(true);
                approveRegistrationRequest(member);
                return true;
            }
        }
        return false;
    }

    public boolean approveMemberAndEnsureAccount(String memberId) {
        for (Member member : DataStore.MEMBERS) {
            if (member.getId().equalsIgnoreCase(memberId)) {
                member.setApproved(true);
                approveRegistrationRequest(member);
                for (Account account : DataStore.ACCOUNTS) {
                    if (account.getOwnerId().equals(member.getId())) {
                        account.setActive(true);
                        return true;
                    }
                }
                DataStore.ACCOUNTS.add(new Account(member.getUsername(), member.getPassword(), Role.MEMBER, true, member.getId()));
                return true;
            }
        }
        return false;
    }

    public Member findById(String memberId) {
        for (Member member : DataStore.MEMBERS) {
            if (member.getId().equalsIgnoreCase(memberId)) {
                return member;
            }
        }
        return null;
    }

    private void approveRegistrationRequest(Member member) {
        for (PendingRequest request : dataStore.pendingRequests()) {
            if (request.getRequestType() == PendingRequest.RequestType.MEMBER_REGISTRATION
                    && request.getUserId().equalsIgnoreCase(member.getId()) && !request.isApproved()) {
                request.setApproved(true);
            }
        }
    }

    public Member findByUsername(String username) {
        for (Member member : DataStore.MEMBERS) {
            if (member.getUsername().equalsIgnoreCase(username)) {
                return member;
            }
        }
        return null;
    }

    public boolean usernameExists(String username, String excludeMemberId) {
        for (Member member : DataStore.MEMBERS) {
            if (member.getUsername().equalsIgnoreCase(username) && !member.getId().equalsIgnoreCase(excludeMemberId)) {
                return true;
            }
        }
        for (Librarian librarian : DataStore.LIBRARIANS) {
            if (librarian.getUsername().equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }

    public boolean updateMember(Member member, int choice, String newValue) {
        if (member == null || findById(member.getId()) != member
                || newValue == null || newValue.trim().isEmpty()) {
            return false;
        }

        String value = newValue.trim();
        switch (choice) {
            case 1 -> member.setFullName(value);
            case 2 -> member.setDateOfBirth(value);
            case 3 -> member.setAddress(value);
            case 4 -> member.setContactInfo(value);
            default -> { return false; }
        }
        return dataStore.saveMember(member);
    }

    public boolean updateMember(String memberId, String fullName, String username) {
        Member member = findById(memberId);
        if (member == null) {
            return false;
        }
        if (usernameExists(username, memberId)) {
            return false;
        }

        member.setFullName(fullName);
        member.setUsername(username);
        for (Account account : DataStore.ACCOUNTS) {
            if (account.getOwnerId().equalsIgnoreCase(memberId)) {
                account.setUsername(username);
            }
        }
        return true;
    }

    public boolean resetMemberPassword(String memberId, String tempPassword) {
        Member member = findById(memberId);
        if (member == null) {
            return false;
        }

        member.setPassword(tempPassword);
        for (Account account : DataStore.ACCOUNTS) {
            if (account.getOwnerId().equalsIgnoreCase(memberId)) {
                account.setPassword(tempPassword);
            }
        }
        return true;
    }

    public boolean deleteMember(String memberId) {
        if (getDeleteMemberFailureReason(memberId) != null) {
            return false;
        }

        for (int i = 0; i < DataStore.ACCOUNTS.size(); i++) {
            if (DataStore.ACCOUNTS.get(i).getOwnerId().equalsIgnoreCase(memberId)) {
                DataStore.ACCOUNTS.remove(i);
                break;
            }
        }

        for (int i = 0; i < DataStore.MEMBERS.size(); i++) {
            if (DataStore.MEMBERS.get(i).getId().equalsIgnoreCase(memberId)) {
                DataStore.MEMBERS.remove(i);
                return true;
            }
        }
        return false;
    }

    public String getDeleteMemberFailureReason(String memberId) {
        if (findById(memberId) == null) {
            return "khong tim thay hoi vien";
        }
        for (BorrowRecord record : DataStore.BORROW_RECORDS) {
            if (!record.getMemberId().equalsIgnoreCase(memberId)) {
                continue;
            }
            if (!record.isReturned()) {
                return "hoi vien dang muon sach chua tra";
            }
            if (record.getFine() > 0 && !record.isFinePaid()) {
                return "hoi vien con tien phat chua thanh toan";
            }
        }
        return null;
    }
}