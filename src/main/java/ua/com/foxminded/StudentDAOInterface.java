package ua.com.foxminded;

public interface StudentDAOInterface {
    public void drop();
    public void create();
    public void insert(Student student);
    public void deleteById(int id);
    public void selectAll();
}
