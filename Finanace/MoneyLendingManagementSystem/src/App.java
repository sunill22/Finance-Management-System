
import java.util.Scanner;
import java.util.ArrayList;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Borrower> borrowers = new ArrayList<>();
        ArrayList<Loan> loans = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n===== MONEY LENDING MANAGEMENT SYSTEM =====");
            System.out.println("1. Add New Borrower & Loan");
            System.out.println("2. View All Borrowers");
            System.out.println("3. View All Loans");
            System.out.println("4. Manage Existing Loan");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\n===== ADD BORROWER =====");

                    System.out.print("Enter Borrower ID: ");
                    int borrowerId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Borrower Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();

                    Borrower borrower = new Borrower(
                            borrowerId, name, phone, address);

                    try {
                        BorrowerDAO.saveBorrower(borrower);
                    } catch (Exception e) {
                        System.out.println("Error saving borrower to database!");
                        e.printStackTrace();
                    }

                    borrowers.add(borrower);

                    System.out.println("\n===== LOAN DETAILS =====");

                    System.out.print("Enter Loan ID: ");
                    int loanId = sc.nextInt();

                    System.out.print("Enter Loan Amount: ");
                    double loanAmount = sc.nextDouble();

                    System.out.println("\nSelect Monthly Interest Rate:");
                    System.out.println("1. 2%");
                    System.out.println("2. 3%");
                    System.out.println("3. 5%");
                    System.out.println("4. 10%");
                    System.out.println("5. Custom Rate");

                    System.out.print("Enter your choice: ");
                    int rateChoice = sc.nextInt();

                    double interestRate;

                    switch (rateChoice) {

                        case 1:
                            interestRate = 2;
                            break;

                        case 2:
                            interestRate = 3;
                            break;

                        case 3:
                            interestRate = 5;
                            break;

                        case 4:
                            interestRate = 10;
                            break;

                        case 5:
                            System.out.print("Enter Custom Rate: ");
                            interestRate = sc.nextDouble();
                            break;

                        default:
                            System.out.println("Invalid rate choice!");
                            continue;
                    }

                    Loan loan = new Loan(
                            loanId, borrowerId, loanAmount, interestRate);
                    try {
                        LoanDAO.saveLoan(loan);
                    } catch (Exception e) {
                        System.out.println("Error saving loan to database!");
                        e.printStackTrace();
                    }

                    loans.add(loan);

                    System.out.println("\nBorrower and Loan added successfully!");

                    break;

                case 2:

                    System.out.println("\n===== ALL BORROWERS =====");

                    if (borrowers.isEmpty()) {
                        System.out.println("No borrowers found.");
                    } else {
                        for (Borrower b : borrowers) {
                            b.displayBorrowerDetails();
                            System.out.println("-------------------------");
                        }
                    }

                    break;

                case 3:

                    System.out.println("\n===== ALL LOANS =====");

                    if (loans.isEmpty()) {
                        System.out.println("No loans found.");
                    } else {
                        for (Loan l : loans) {
                            l.displayLoanDetails();
                            System.out.println("-------------------------");
                        }
                    }

                    break;

                case 4:

                    System.out.print("Enter Loan ID to manage: ");
                    int searchLoanId = sc.nextInt();

                    Loan selectedLoan = null;

                    for (Loan l : loans) {
                        if (l.getLoanId() == searchLoanId) {
                            selectedLoan = l;
                            break;
                        }
                    }

                    if (selectedLoan == null) {
                        System.out.println("Loan not found!");
                    } else {
                        System.out.println("\nLoan found successfully!");
                        selectedLoan.displayLoanDetails();
                    }

                    break;

                case 5:

                    System.out.println("Exiting system. Goodbye!");
                    break;

                default:

                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
