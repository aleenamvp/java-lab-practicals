import java.sql.*;

public class Practical11 {
    public static void main(String[] args) throws SQLException {

        Connection con = DriverManager.getConnection("jdbc:sqlite:lab.db");

        // Create table
        Statement st = con.createStatement();
        st.execute("CREATE TABLE IF NOT EXISTS emp(id INTEGER PRIMARY KEY, name TEXT, salary REAL)");

        // Insert
        PreparedStatement ins = con.prepareStatement("INSERT INTO emp VALUES(?,?,?)");
        ins.setInt(1, 101);
        ins.setString(2, "Babar");
        ins.setDouble(3, 75000);
        ins.executeUpdate();

        // Update
        PreparedStatement up = con.prepareStatement("UPDATE emp SET salary=? WHERE id=?");
        up.setDouble(1, 80000);
        up.setInt(2, 101);
        up.executeUpdate();

        // Read
        ResultSet rs = st.executeQuery("SELECT * FROM emp");

        while (rs.next())
            System.out.println(rs.getInt("id") + " " +
                rs.getString("name") + " " +
                rs.getDouble("salary"));

        // Delete
        PreparedStatement del = con.prepareStatement("DELETE FROM emp WHERE id=?");
        del.setInt(1, 101);
        del.executeUpdate();

        System.out.println("Deleted");

        con.close();
    }
}
