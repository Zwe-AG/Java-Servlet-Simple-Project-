package bean;

public class Course {

    private int id;
    private String name;

    public Course() {}

    // insert data from course database
    public Course(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // get data from course database
    public int getId() { return id; }
    
    // get data from course database
    public String getName() { return name; }
}