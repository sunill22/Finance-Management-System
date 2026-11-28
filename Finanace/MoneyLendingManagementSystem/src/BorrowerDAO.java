import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BorrowerDAO {

    public static void saveBorrower(Borrower borrower)
            throws SQLException {

        String sql = "INSERT INTO borrowers "
                + "(borrower_id, borrower_name, phone_number, address) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, borrower.getBorrowerId());
            statement.setString(2, borrower.getBorrowerName());
            statement.setString(3, borrower.getPhoneNumber());
            statement.setString(4, borrower.getAddress());

            statement.executeUpdate();

            System.out.println("Borrower saved successfully in MySQL!");
        }
    }
}
