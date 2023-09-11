package ua.com.foxminded;

public interface GroupDAOInterface {
    public void drop();
    public void create();
    public void insert(Group group);
    public void deleteById(int id);
    public void selectAll();
}
