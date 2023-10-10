package ua.com.foxminded.dao;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import ua.com.foxminded.domain.Course;

public interface CourseDao {

    void insert(Course course) throws IOException, SQLException;

    void update(Course course) throws IOException, SQLException;

    void deleteById(int id) throws IOException, SQLException;

    List<Course> selectAll() throws IOException, SQLException;
}
