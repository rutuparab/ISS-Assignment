// Concepts Covered:
// JDBC, DriverManager, Connection, PreparedStatement

import java.sql.*;

public class JdbcDemo {

    public static void main(String[] args) throws Exception {

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/test", "root", "root");

        PreparedStatement ps =
                con.prepareStatement("SELECT * FROM student");

        ResultSet rs = ps.executeQuery();

        while (rs.next())
            System.out.println(rs.getInt(1));

        con.close();
    }
}
