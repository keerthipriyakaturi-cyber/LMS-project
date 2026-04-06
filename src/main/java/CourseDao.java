import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class CourseDao {

    // ADD COURSE METHOD
    public static void addCourse(String courseName, String instructor) {

        try {

            Connection con = DBconnection.getConnection();

            String query = "INSERT INTO courses(course_name, instructor) VALUES(?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, courseName);
            ps.setString(2, instructor);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Course added successfully");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }


    // VIEW COURSES METHOD
    public static void viewCourses() {

        try {

            Connection con = DBconnection.getConnection();

            String query = "SELECT * FROM courses";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            System.out.println("---------------------------------------");
            System.out.println("ID\tCourse Name\tInstructor");
            System.out.println("---------------------------------------");

            while(rs.next()) {

                int id = rs.getInt("course_id");
                String name = rs.getString("course_name");
                String instructor = rs.getString("instructor");

                System.out.println(id + "\t" + name + "\t" + instructor);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
