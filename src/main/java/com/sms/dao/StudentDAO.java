package studentmanagementderby.src.main.java.com.sms.dao;

import studentmanagementderby.src.main.java.com.sms.db.DBConnection;
import studentmanagementderby.src.main.java.com.sms.model.Student;
import java.sql.*;

public class StudentDAO {

    public StudentDAO() {
        createTable();
    }

    private void createTable() {
        String sql = "CREATE TABLE students ("
                   + "id INT PRIMARY KEY, "
                   + "name VARCHAR(50), "
                   + "age INT, "
                   + "course VARCHAR(50)"
                   + ")";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            st.executeUpdate(sql);

        } catch (SQLException e) {
            // Table already exists → safe to ignore
        }
    }

    public void addStudent(Student s) {
        String sql = "INSERT INTO students VALUES (?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, s.getId());
            ps.setString(2, s.getName());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getCourse());

            ps.executeUpdate();
            System.out.println("Student added successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewStudents() {
        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getInt("age") + " | " +
                        rs.getString("course")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Student deleted");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}