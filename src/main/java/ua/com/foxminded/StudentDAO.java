package ua.com.foxminded;

public interface StudentDAO {
    public void drop();
    public void create();
    public void insert(Student student);
    public void deleteById(int id);
    public void selectAll();
    public void selectByCourseName(String course);
}
