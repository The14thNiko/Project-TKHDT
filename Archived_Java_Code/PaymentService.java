import java.time.LocalDate;

public class PaymentService {
    private static final double OVERDUE_FINE = 5000;

    public PaymentTransaction payFine(String memberId, String borrowRecordId, double amount) {
        BorrowRecord target = null;
        for (BorrowRecord record : DataStore.BORROW_RECORDS) {
            if (record.getId().equalsIgnoreCase(borrowRecordId) && record.getMemberId().equals(memberId)) {
                target = record;
                break;
            }
        }

        if (target == null) {
            PaymentTransaction notFound = new PaymentTransaction(
                    DataStore.nextPaymentId(), borrowRecordId, memberId, amount, false, "Khong tim thay phieu muon");
            DataStore.PAYMENTS.add(notFound);
            return notFound;
        }

        double required = target.getFine();
        boolean success = amount >= required && required > 0;
        String message;

        if (required <= 0) {
            message = "Khong co phi phat can thanh toan";
            success = true;
        } else if (success) {
            target.setFinePaid(true);
            message = "Giao dich thanh cong";
        } else {
            message = "Giao dich that bai - so tien khong du";
        }

        PaymentTransaction transaction = new PaymentTransaction(
                DataStore.nextPaymentId(), target.getId(), memberId, amount, success, message);
        DataStore.PAYMENTS.add(transaction);

        if (success) {
            Member member = new MemberService().findById(memberId);
            if (member != null) {
                boolean stillUnpaid = new BorrowService().hasUnpaidFine(memberId);
                if (!stillUnpaid) {
                    member.setBlocked(false);
                }
            }
        }

        return transaction;
    }

    public PaymentTransaction simulateFinePayment(String memberId, String borrowRecordId, boolean success) {
        BorrowRecord target = null;
        for (BorrowRecord record : DataStore.BORROW_RECORDS) {
            if (record.getId().equalsIgnoreCase(borrowRecordId)
                    && record.getMemberId().equalsIgnoreCase(memberId)) {
                target = record;
                break;
            }
        }

        if (target == null || !target.getDueDate().isBefore(LocalDate.now()) || target.isFinePaid()) {
            PaymentTransaction transaction = new PaymentTransaction(
                    DataStore.nextPaymentId(), borrowRecordId, memberId, OVERDUE_FINE, false,
                    "Khong tim thay khoan phat qua han hop le");
            DataStore.PAYMENTS.add(transaction);
            return transaction;
        }

        target.setFine(OVERDUE_FINE);
        PaymentTransaction transaction = new PaymentTransaction(
                DataStore.nextPaymentId(), target.getId(), memberId, OVERDUE_FINE, success,
                success ? "Thanh toan tien phat thanh cong" : "Giao dich that bai");
        DataStore.PAYMENTS.add(transaction);

        Member member = new MemberService().findById(memberId);
        if (member != null && !target.isDemoFineOnly()) {
            if (success) {
                target.setFinePaid(true);
                member.setBlocked(new BorrowService().hasUnpaidFine(memberId));
            } else {
                member.setBlocked(true);
            }
        } else if (success) {
            target.setFinePaid(true);
        }
        return transaction;
    }
}
