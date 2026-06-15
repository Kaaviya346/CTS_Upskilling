import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JDBCInsertUpdate {

    public static void main(String[] args) {

        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college",
                    "root",
                    "root");

            // INSERT Record
            String insertQuery = "INSERT INTO students VALUES (?, ?, ?)";
            PreparedStatement ps1 = con.prepareStatement(insertQuery);

            ps1.setInt(1, 6);
            ps1.setString(2, "Anitha");
            ps1.setInt(3, 20);

            int insertRows = ps1.executeUpdate();

            if (insertRows > 0) {
                System.out.println("Student inserted successfully");
            }

            // UPDATE Record
            String updateQuery = "UPDATE students SET age=? WHERE id=?";
            PreparedStatement ps2 = con.prepareStatement(updateQuery);

            ps2.setInt(1, 21);
            ps2.setInt(2, 6);

            int updateRows = ps2.executeUpdate();

            if (updateRows > 0) {
                System.out.println("Student updated successfully");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}