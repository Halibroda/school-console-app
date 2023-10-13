package ua.com.foxminded.dao;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import ua.com.foxminded.domain.Group;

public interface GroupDao {
    void insert(Group group) throws IOException, SQLException;
    void deleteById(int id) throws IOException, SQLException;
    List<Group>  selectAll() throws IOException, SQLException;
    Map<String, Integer> selectByNumberOfStudents(int maxNumberOfStudents) throws IOException, SQLException;
}
