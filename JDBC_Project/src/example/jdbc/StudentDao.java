package example.jdbc;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;

public class StudentDao implements DaoInterface<Student, Integer> {

    @Override
    public Collection<Student> getAll() {
        Collection<Student> list = new ArrayList<>();
        String sql = "SELECT student_id, student_name, student_city FROM students";

        try (
            Connection con = JdbcUtils.getConnection();
            Statement stmt = con.createStatement(); 
            ResultSet rs = stmt.executeQuery(sql);
        ) {
            while (rs.next()) {
                int id = rs.getInt("student_id");
                String name = rs.getString("student_name");
                String city = rs.getString("student_city");
                list.add(new Student(id, name, city));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return list;
    }

    @Override
    public Student getOne(Integer id) {
        Student std = null;
        String sql = "SELECT student_id, student_name, student_city FROM students WHERE student_id = ?";

        try (
            Connection con = JdbcUtils.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);
        ) {
            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    std = new Student(
                        rs.getInt("student_id"),
                        rs.getString("student_name"),
                        rs.getString("student_city")
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return std;
    }

    @Override
    public void create(Student st) {
        String sql = "INSERT INTO students (student_id, student_name, student_city) VALUES (?, ?, ?)";

        try (
            Connection con = JdbcUtils.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);
        ) {
            pstmt.setInt(1, st.getStudentId());
            pstmt.setString(2, st.getName());
            pstmt.setString(3, st.getCity());

            int count = pstmt.executeUpdate();
            System.out.println(count + " row inserted.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Student st) {
        String sql = "UPDATE students SET student_name = ?, student_city = ? WHERE student_id = ?";

        try (
            Connection con = JdbcUtils.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);
        ) {
            pstmt.setString(1, st.getName());
            pstmt.setString(2, st.getCity());
            pstmt.setInt(3, st.getStudentId());

            int count = pstmt.executeUpdate();
            System.out.println(count + " row updated.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Integer id) {
        String sql = "DELETE FROM students WHERE student_id = ?";

        try (
            Connection con = JdbcUtils.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);
        ) {
            pstmt.setInt(1, id);

            int count = pstmt.executeUpdate();
            System.out.println(count + " row deleted.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

