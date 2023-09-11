package ua.com.foxminded;

public interface CourseDAOInterface {
    public void drop();
    public void create();
    public void insert(Course course);
    public void deleteById(int id);
    public void selectAll();
}
