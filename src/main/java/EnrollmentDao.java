import java.sql.Connection;
import java.sql.PreparedStatement;

public class EnrollmentDao {

    public static void enrollCourse(int userId,int courseId){

        try{

            Connection con=DBconnection.getConnection();

            String query="insert into enrollments(user_id,course_id) values(?,?)";

            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,userId);
            ps.setInt(2,courseId);

            ps.executeUpdate();

            System.out.println("Enrollment Successful");

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
