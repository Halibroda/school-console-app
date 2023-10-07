package ua.com.foxminded.dao;

import java.util.List;

import ua.com.foxminded.domain.Course;

public interface CourseDao {
//    void drop();
//    void create();
    void insert(Course course);
    void update(Course course);
    void deleteById(int id);
    List<Course> selectAll();
}
