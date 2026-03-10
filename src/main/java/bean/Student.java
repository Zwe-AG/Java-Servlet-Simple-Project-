package bean;

import java.io.Serializable;

public class Student implements Serializable {
    private int id;
    private String name;
    private String email;
    private int courseId;
    private String courseName;

    public Student() {
    }

    // insert data from student database  
    public Student(int id, String name, String email, int courseId, String courseName) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.courseId = courseId;
        this.courseName = courseName;
    }

  // get data from student database 
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    } 

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    } 

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    } 

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    } 

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
}