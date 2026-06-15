import java.sql.*;

public class Transaction {

    public static void main(String[] args) {

        Connection con = null;

        try {

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bankdb",
                    "root",
                    "root");

            con.setAutoCommit(false);

            PreparedStatement debit =
                con.prepareStatement(
                "UPDATE accounts SET balance=balance-? WHERE id=?");

            debit.setDouble(1, 2000);
            debit.setInt(2, 1);
            debit.executeUpdate();

            PreparedStatement credit =
                con.prepareStatement(
                "UPDATE accounts SET balance=balance+? WHERE id=?");

            credit.setDouble(1, 2000);
            credit.setInt(2, 2);

            credit.executeUpdate();

            con.commit();

            System.out.println(
                "Transaction Completed Successfully");

        } catch(Exception e) {

            try {
                if(con != null) {
                    con.rollback();
                    System.out.println(
                        "Transaction Rolled Back");
                }
            }
            catch(Exception ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }
    }
}