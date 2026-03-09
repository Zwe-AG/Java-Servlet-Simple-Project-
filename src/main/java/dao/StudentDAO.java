package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.Student;

public class StudentDAO {

    private String url = "jdbc:h2:tcp://localhost/~/exam";
    private String user = "sa";
    private String pass = "";

    private Connection getConnection() throws Exception {
        Class.forName("org.h2.Driver");
        return DriverManager.getConnection(url, user, pass);
    }

    // 一覧表示
    public List<Student> findAll() throws Exception {

        List<Student> list = new ArrayList<>();

        String sql =
            "SELECT s.id, s.name, c.id AS course_id, c.name AS course_name " +
            "FROM student s JOIN course c ON s.course_id = c.id " +  // ← 修正
            "ORDER BY s.id";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setCourseId(rs.getInt("course_id"));
                s.setCourseName(rs.getString("course_name"));
                list.add(s);
            }
        }

        return list;
    }

    // 名前検索
    public List<Student> findByName(String keyword) throws Exception {

        List<Student> list = new ArrayList<>();

        String sql =
            "SELECT s.id, s.name, c.id AS course_id, c.name AS course_name " +
            "FROM student s JOIN course c ON s.course_id = c.id " + 
            "WHERE s.name LIKE ? ORDER BY s.id";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Student s = new Student();
                    s.setId(rs.getInt("id"));
                    s.setName(rs.getString("name"));
                    s.setCourseId(rs.getInt("course_id"));
                    s.setCourseName(rs.getString("course_name"));
                    list.add(s);
                }
            }
        }

        return list;
    }

    // 追加
    public void insert(Student s) throws Exception {

        String sql = "INSERT INTO student VALUES (?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, s.getId());
            ps.setString(2, s.getName());
            ps.setInt(3, s.getCourseId());  // ← DBのCOURSEに入る
            ps.executeUpdate();
        }
    }
}