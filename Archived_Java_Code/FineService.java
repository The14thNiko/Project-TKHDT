import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FineService {
    public double calculateFine(BorrowRecord record) {
        if (record == null || record.isReturned()) {
            return 0;
        }
        long lateDays = LocalDate.now().isAfter(record.getDueDate())
                ? java.time.temporal.ChronoUnit.DAYS.between(record.getDueDate(), LocalDate.now())
                : 0;
        return lateDays * 5000;
    }

    public void applyPenaltyIfNeeded(Member member, BorrowRecord record) {
        if (member == null || record == null) {
            return;
        }
        double fine = calculateFine(record);
        record.setFine(fine);
        if (fine > 0) {
            member.setBlocked(true);
        }
    }

    public List<BorrowRecord> getOverdueForMember(String memberId) {
        List<BorrowRecord> result = new ArrayList<>();
        for (BorrowRecord record : DataStore.BORROW_RECORDS) {
            if (record.getMemberId().equals(memberId) && !record.isReturned() && record.getDueDate().isBefore(LocalDate.now())) {
                result.add(record);
            }
        }
        return result;
    }
}
