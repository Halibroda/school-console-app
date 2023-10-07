package ua.com.foxminded.dao;

import java.util.List;

import ua.com.foxminded.domain.Group;

public interface GroupDao {
//    void drop();
//    void create();
    void insert(Group group);
    void deleteById(int id);
    List<Group>  selectAll();
    List<Group>  selectByNumberOfStudents(int maxNumberOfStudents);
}
