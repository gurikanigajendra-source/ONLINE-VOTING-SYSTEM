import java.sql.*;

public class ResultProcessing {
    public static void showResults(Connection con) throws Exception {
        String query = "SELECT c.name, COUNT(v.vote_id) AS votes " +
                       "FROM candidates c LEFT JOIN votes v " +
                       "ON c.candidate_id=v.candidate_id GROUP BY c.candidate_id";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while(rs.next()) {
            System.out.println(rs.getString("name") + " - " + rs.getInt("votes"));
        }
    }
}