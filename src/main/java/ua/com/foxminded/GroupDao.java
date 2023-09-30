package ua.com.foxminded;

public interface GroupDao {
    public void drop();
    public void create();
    public void insert(Group group);
    public void deleteById(int id);
    public void selectAll();
    public void selectByNumberOfStudents(int maxNumberOfStudents);
}
