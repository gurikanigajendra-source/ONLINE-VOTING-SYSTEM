import java.sql.*;

public class VotingModule {
    public static void vote(Connection con, int voterId, int candidateId) throws Exception {
        String query = "INSERT INTO votes(voter_id,candidate_id) VALUES(?,?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, voterId);
        ps.setInt(2, candidateId);
        ps.executeUpdate();
        System.out.println("Vote Casted");
    }
}