import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while(true){

            System.out.println("1 Register");
            System.out.println("2 Add Course");
            System.out.println("3 View Courses");
            System.out.println("4 Enroll Course");

            int choice=sc.nextInt();

            switch(choice){

                case 1:

                    System.out.println("Enter name");
                    String name=sc.next();

                    System.out.println("Enter email");
                    String email=sc.next();

                    System.out.println("Enter password");
                    String password=sc.next();

                    UserDao.registerUser(name,email,password);

                    break;

                case 2:

                    System.out.println("Enter course name");
                    String cname=sc.next();

                    System.out.println("Enter instructor");
                    String ins=sc.next();

                    CourseDao.addCourse(cname,ins);

                    break;

                case 3:

                    CourseDao.viewCourses();

                    break;


                case 4:

                    System.out.println("Enter user id");
                    int uid=sc.nextInt();

                    System.out.println("Enter course id");
                    int cid=sc.nextInt();

                    EnrollmentDao.enrollCourse(uid,cid);

                    break;

            }

        }

    }
}
