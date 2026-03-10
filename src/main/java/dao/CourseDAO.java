package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.Course;

public class CourseDAO {

	
	// database connection
    private String url = "jdbc:h2:tcp://localhost/~/exam";
    private String user = "sa";
    private String pass = "";

    // check database connection 
    private Connection getConnection() throws Exception {
        Class.forName("org.h2.Driver");
        return DriverManager.getConnection(url, user, pass);
    }

    // course list from database
    public List<Course> findAll() throws Exception {

        List<Course> list = new ArrayList<>();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM course");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Course(
                        rs.getInt("id"),
                        rs.getString("name")
                ));
            }
        }

        return list;
    }
}