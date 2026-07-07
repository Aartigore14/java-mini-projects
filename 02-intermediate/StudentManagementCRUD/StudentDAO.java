import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    Connection con = DBConnection.getConnection();

    // Insert Student
    public void addStudent(Student s) {

        String sql = "INSERT INTO students(name, age, course) VALUES(?,?,?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getCourse());

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Student Added Successfully");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // Display Students
    public void viewStudents() {

        String sql = "SELECT * FROM students";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                System.out.println("----------------------");
                System.out.println("ID : " + rs.getInt("id"));
                System.out.println("Name : " + rs.getString("name"));
                System.out.println("Age : " + rs.getInt("age"));
                System.out.println("Course : " + rs.getString("course"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Update Student
    public void updateStudent(Student s) {

        String sql = "UPDATE students SET name=?, age=?, course=? WHERE id=?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getCourse());
            ps.setInt(4, s.getId());

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Student Updated Successfully");
            else
                System.out.println("Student Not Found");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Delete Student
    public void deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE id=?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Student Deleted Successfully");
            else
                System.out.println("Student Not Found");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

}