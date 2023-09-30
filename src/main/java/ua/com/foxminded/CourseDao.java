package ua.com.foxminded;

public interface CourseDao {
    public void drop();
    public void create();
    public void insert(Course course);
    public void update(Course course);
    public void deleteById(int id);
    public void selectAll();
}
