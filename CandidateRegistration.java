import java.sql.*;

public class CandidateRegistration {
    public static void addCandidate(Connection con, String name, String party) throws Exception {
        String query = "INSERT INTO candidates(name,party) VALUES(?,?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, name);
        ps.setString(2, party);
        ps.executeUpdate();
        System.out.println("Candidate Added");
    }
}