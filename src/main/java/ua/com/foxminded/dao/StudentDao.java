package ua.com.foxminded.dao;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import ua.com.foxminded.domain.Course;
import ua.com.foxminded.domain.Student;

public interface StudentDao {
    void insertWithName(Student student) throws SQLException, IOException;
    void insertWithGroup(Student student) throws SQLException, IOException;
    void insertCourse(int studentId, int courseId) throws SQLException, IOException;
    void deleteById(int id) throws SQLException, IOException;
    void deleteCourseById(int id) throws SQLException, IOException;
    void deleteCourseByStudentIdAndCourseId(int studentId, int courseId) throws SQLException, IOException;
    List<Student> selectAll() throws SQLException, IOException;
    List<Student> selectByCourseName(String course) throws SQLException, IOException;
    Map<Student, Course> selectAllCourses() throws SQLException, IOException;
    List<Course> selectCoursesByStudentId(int studentId) throws SQLException, IOException;
}
