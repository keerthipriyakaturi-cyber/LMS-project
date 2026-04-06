import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserDao {

    public static void registerUser(String name,String email,String password) {

        try {

            Connection con = DBconnection.getConnection();

            String query = "insert into users(name,email,password,role) values(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1,name);
            ps.setString(2,email);
            ps.setString(3,password);
            ps.setString(4,"student");

            ps.executeUpdate();

            System.out.println("Registration Successful");

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
