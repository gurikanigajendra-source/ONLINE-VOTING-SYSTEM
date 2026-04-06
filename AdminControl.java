import java.sql.*;

public class AdminControl {
    public static void deleteVoter(Connection con, int id) throws Exception {
        PreparedStatement ps = con.prepareStatement("DELETE FROM voters WHERE voter_id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Voter Deleted");
    }
}