
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LoanDAO {

    public static void saveLoan(Loan loan) throws SQLException {

        String sql = "INSERT INTO loans "
                + "(loan_id, borrower_id, original_amount, "
                + "remaining_principal, monthly_interest_rate) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, loan.getLoanId());
            statement.setInt(2, loan.getBorrowerId());
            statement.setDouble(3, loan.getOriginalAmount());
            statement.setDouble(4, loan.getRemainingPrincipal());
            statement.setDouble(5, loan.getMonthlyInterestRate());

            statement.executeUpdate();

            System.out.println("Loan saved successfully in MySQL!");
        }
    }
}
