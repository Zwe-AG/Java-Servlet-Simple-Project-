package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.Student;

public class StudentDAO {

	// database connection
    private final String URL = "jdbc:h2:tcp://localhost/~/exam";
    private final String USER = "sa";
    private final String PASS = "";

    // check database connection
    private Connection getConnection() throws Exception {
        Class.forName("org.h2.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // show all students from database 
    public List<Student> findAll() throws Exception {
        List<Student> list = new ArrayList<>();

        String sql = """
            SELECT s.id, s.name, s.email, c.id AS course_id, c.name AS course_name
            FROM student s
            JOIN course c ON s.course_id = c.id
            ORDER BY s.id
        """;

        try (
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
                Student s = new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getInt("course_id"),
                    rs.getString("course_name")
                );
                list.add(s);
            }
        }

        return list;
    }

    // search student from database
    public List<Student> searchByName(String keyword) throws Exception {
        List<Student> list = new ArrayList<>();

        String sql = """
            SELECT s.id, s.name, s.email, c.id AS course_id, c.name AS course_name
            FROM student s
            JOIN course c ON s.course_id = c.id
            WHERE LOWER(s.name) LIKE LOWER(?)
            ORDER BY s.id
        """;

        try (
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Student s = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("course_id"),
                        rs.getString("course_name")
                    );
                    list.add(s);
                }
            }
        }

        return list;
    }

    // find id 
    public Student findById(int id) throws Exception {
        Student student = null;

        String sql = """
            SELECT s.id, s.name, s.email, c.id AS course_id, c.name AS course_name
            FROM student s
            JOIN course c ON s.course_id = c.id
            WHERE s.id = ?
        """;

        try (
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    student = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("course_id"),
                        rs.getString("course_name")
                    );
                }
            }
        }

        return student;
    }

    // create student 
    public void insert(Student student) throws Exception {
        String sql = "INSERT INTO student(name, email, course_id) VALUES(?, ?, ?)";

        try (
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getCourseId());
            ps.executeUpdate();
        }
    }

    // update data
    public void update(Student student) throws Exception {
        String sql = "UPDATE student SET name = ?, email = ?, course_id = ? WHERE id = ?";

        try (
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getCourseId());
            ps.setInt(4, student.getId());
            ps.executeUpdate();
        }
    }

    // delete data
    public void delete(int id) throws Exception {
        String sql = "DELETE FROM student WHERE id = ?";

        try (
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}