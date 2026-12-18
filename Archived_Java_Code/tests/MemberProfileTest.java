import java.util.List;

public class MemberProfileTest {
    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    public static void main(String[] args) {
        DataStore dataStore = DataStore.getInstance();
        MemberService service = new MemberService(dataStore);
        Member member = service.findById("HV1");
        check(member != null, "Seed member must exist");
        String username = member.getUsername();
        String birthDate = member.getDateOfBirth();
        String address = member.getAddress();
        String contact = member.getContactInfo();

        check(service.updateMember(member, 1, " New Name "), "Name update failed");
        check(member.getFullName().equals("New Name"), "Name was not saved");
        check(member.getDateOfBirth().equals(birthDate) && member.getAddress().equals(address)
                && member.getContactInfo().equals(contact), "Name update changed another field");
        check(service.updateMember(member, 2, "01/01/2000"), "Birth date update failed");
        check(service.updateMember(member, 3, "New address"), "Address update failed");
        check(service.updateMember(member, 4, "new@example.com"), "Contact update failed");
        Member saved = service.findById(member.getId());
        check(saved == member && saved.getDateOfBirth().equals("01/01/2000")
                && saved.getAddress().equals("New address")
                && saved.getContactInfo().equals("new@example.com")
                && saved.getUsername().equals(username), "Saved profile is incorrect");

        check(!service.updateMember(member, 0, "Invalid"), "Invalid choice accepted");
        check(!service.updateMember(member, 5, "Invalid"), "Invalid choice accepted");
        check(!service.updateMember(member, 1, "  "), "Empty value accepted");
        check(!service.updateMember(member, 1, null), "Null value accepted");
        check(!service.updateMember(null, 1, "Invalid"), "Null member accepted");
        Member detached = new Member(member.getId(), "Detached", "other", "password", true);
        check(!service.updateMember(detached, 1, "Invalid"), "Detached member accepted");
        check(!dataStore.saveMember(detached), "Detached member saved");
        check(saved.getFullName().equals("New Name") && detached.getFullName().equals("Detached"),
                "Rejected update changed a member");

        Member registration = (Member) new AuthService().register(
            "Pending Member", "pending-registration-test", "password", Role.MEMBER);
        check(registration != null, "Member registration failed");
        List<PendingRequest> registrationRequests = service.getPendingRegistrationRequests();
        PendingRequest registrationRequest = null;
        for (PendingRequest request : registrationRequests) {
            if (request.getUserId().equals(registration.getId())) registrationRequest = request;
        }
        check(registrationRequest != null
            && registrationRequest.getRequestType() == PendingRequest.RequestType.MEMBER_REGISTRATION
            && registrationRequest.getBookIds().isEmpty(), "Member-registration request was not created");
        check(service.approveMemberAndEnsureAccount(registration.getId())
            && registrationRequest.isApproved() && registrationRequest.getApprovalDate() != null,
            "Member-registration request approval was not recorded");
        System.out.println("Member profile tests passed.");
    }
}