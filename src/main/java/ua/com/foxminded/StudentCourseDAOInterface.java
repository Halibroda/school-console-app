package ua.com.foxminded;

public interface StudentCourseDAOInterface {
    public void drop();
    public void create();
    public void insert(StudentCourse studentCourse);
    public void deleteById(int id);
    public void selectAll();
}
