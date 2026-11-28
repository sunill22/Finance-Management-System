
import java.util.ArrayList;

public class Loan {

    private int loanId;
    private int borrowerId;

    private double originalAmount;
    private double remainingPrincipal;
    private double monthlyInterestRate;

    // Store monthly interest records
    private ArrayList<InterestRecord> interestRecords;

    // Constructor
    public Loan(int loanId, int borrowerId,
            double originalAmount,
            double monthlyInterestRate) {

        this.loanId = loanId;
        this.borrowerId = borrowerId;

        this.originalAmount = originalAmount;
        this.remainingPrincipal = originalAmount;

        this.monthlyInterestRate = monthlyInterestRate;

        interestRecords = new ArrayList<>();
    }

    // Calculate monthly interest
    public double calculateInterest() {

        return remainingPrincipal * monthlyInterestRate / 100;
    }

    // Generate monthly interest
    public void addMonthlyInterest(String month) {

        if (remainingPrincipal <= 0) {
            System.out.println("Loan is already closed!");
            return;
        }

        // Prevent duplicate month records
        for (InterestRecord record : interestRecords) {

            if (record.month.equalsIgnoreCase(month)) {
                System.out.println("Interest already generated for this month!");
                return;
            }
        }

        double interest = calculateInterest();

        InterestRecord record = new InterestRecord(month, interest);

        interestRecords.add(record);

        System.out.println("Monthly interest generated successfully!");
        System.out.println("Month: " + month);
        System.out.println("Interest: Rs. " + interest);
    }

    // Calculate total pending interest
    public double getTotalPendingInterest() {

        double total = 0;

        for (InterestRecord record : interestRecords) {

            total += record.getPendingAmount();
        }

        return total;
    }

    // Pay interest using oldest month first
    public void payInterest(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid payment amount!");
            return;
        }

        double totalPending = getTotalPendingInterest();

        if (totalPending <= 0) {
            System.out.println("No pending interest!");
            return;
        }

        if (amount > totalPending + 0.001) {
            System.out.println("Payment exceeds total pending interest!");
            return;
        }

        double remainingPayment = amount;

        // Clear oldest pending interest first
        for (InterestRecord record : interestRecords) {

            if (remainingPayment <= 0.001) {
                break;
            }

            double pending = record.getPendingAmount();

            if (pending > 0) {

                double payment = Math.min(
                        remainingPayment, pending);

                record.amountPaid += payment;

                remainingPayment -= payment;
            }
        }

        System.out.println("Interest payment successful!");
        System.out.println("Amount Paid: Rs. " + amount);
        System.out.println("Total Pending Interest: Rs. "
                + getTotalPendingInterest());
    }

    // Repay principal
    public void repayPrincipal(double amount) {

        if (amount <= 0) {

            System.out.println("Invalid repayment amount!");

        } else if (amount > remainingPrincipal) {

            System.out.println("Repayment exceeds remaining loan!");

        } else {

            remainingPrincipal -= amount;

            System.out.println("Principal repayment successful!");
        }
    }

    // Display monthly interest history
    public void displayInterestHistory() {

        System.out.println("\n===== MONTHLY INTEREST HISTORY =====");

        if (interestRecords.isEmpty()) {
            System.out.println("No interest records available.");
        }

        for (InterestRecord record : interestRecords) {

            System.out.println("Month: " + record.month);

            System.out.println("Interest: Rs. " + record.interestAmount);

            System.out.println("Paid: Rs. " + record.amountPaid);

            System.out.println("Pending: Rs. "
                    + record.getPendingAmount());

            System.out.println("Status: " + record.getStatus());

            System.out.println("-----------------------------");
        }

        System.out.println("Total Pending Interest: Rs. "
                + getTotalPendingInterest());
    }

    // Get Loan ID
    public int getLoanId() {
        return loanId;
    }

    // Get Borrower ID
    public int getBorrowerId() {
        return borrowerId;
    }

    // Get Original Loan Amount
    public double getOriginalAmount() {
        return originalAmount;
    }

    // Get Remaining Principal
    public double getRemainingPrincipal() {
        return remainingPrincipal;
    }

    // Get Monthly Interest Rate
    public double getMonthlyInterestRate() {
        return monthlyInterestRate;
    }

    // Display loan details
    public void displayLoanDetails() {

        System.out.println("\n===== LOAN DETAILS =====");

        System.out.println("Loan ID              : " + loanId);

        System.out.println("Borrower ID          : " + borrowerId);

        System.out.println("Original Loan Amount : " + originalAmount);

        System.out.println("Remaining Principal  : " + remainingPrincipal);

        System.out.println("Monthly Interest Rate: " + monthlyInterestRate + "%");

        System.out.println("Current Monthly Interest: Rs. "
                + calculateInterest());

        System.out.println("Total Pending Interest: Rs. "
                + getTotalPendingInterest());
    }

    // Inner class for monthly interest records
    private static class InterestRecord {

        private String month;
        private double interestAmount;
        private double amountPaid;

        public InterestRecord(String month, double interestAmount) {

            this.month = month;
            this.interestAmount = interestAmount;
            this.amountPaid = 0;
        }

        public double getPendingAmount() {

            return Math.max(0, interestAmount - amountPaid);
        }

        public String getStatus() {

            if (getPendingAmount() <= 0.001) {
                return "PAID";
            } else if (amountPaid > 0) {
                return "PARTIALLY PAID";
            } else {
                return "UNPAID";
            }
        }
    }
}
