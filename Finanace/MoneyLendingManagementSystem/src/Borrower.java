
public class Borrower {

    private int borrowerId;
    private String borrowerName;
    private String phoneNumber;
    private String address;

    // Constructor
    public Borrower(int borrowerId, String borrowerName,
            String phoneNumber, String address) {

        this.borrowerId = borrowerId;
        this.borrowerName = borrowerName;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    // Getter methods

    public int getBorrowerId() {
        return borrowerId;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    // Setter methods

    public void setBorrowerName(String borrowerName) {
        this.borrowerName = borrowerName;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Display method

    public void displayBorrowerDetails() {

        System.out.println("Borrower ID  : " + borrowerId);
        System.out.println("Name         : " + borrowerName);
        System.out.println("Phone Number : " + phoneNumber);
        System.out.println("Address      : " + address);
    }
}
