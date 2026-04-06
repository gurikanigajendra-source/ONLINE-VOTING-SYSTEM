import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Connection con = DBConnection.getConnection();
        Scanner sc = new Scanner(System.in);

        System.out.println("1.Register 2.Vote 3.Results");
        int ch = sc.nextInt();

        if(ch == 1){
            VoterRegistration.register(con,"Vivek","vivek@gmail.com","123");
        }
        else if(ch == 2){
            VotingModule.vote(con,1,1);
        }
        else if(ch == 3){
            ResultProcessing.showResults(con);
        }
    }
}