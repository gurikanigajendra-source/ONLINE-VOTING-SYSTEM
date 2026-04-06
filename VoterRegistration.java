import java.sql.*;

public class VoterRegistration {
    public static void register(Connection con, String name, String email, String password) throws Exception {
        String query = "INSERT INTO voters(name,email,password) VALUES(?,?,?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, name);
        ps.setString(2, email);
        ps.setString(3, password);
        ps.executeUpdate();
        System.out.println("Voter Registered");
    }
}