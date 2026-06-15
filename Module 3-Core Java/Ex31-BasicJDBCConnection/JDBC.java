import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBC {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "root";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(
                            url,
                            username,
                            password);

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(
                            "SELECT * FROM students");

            System.out.println(
                    "Connected Successfully");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("id")
                        + " "
                        + rs.getString("sname")
                        + " "
                        + rs.getInt("age"));
            }

            rs.close();
            st.close();
            con.close();

        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }
}