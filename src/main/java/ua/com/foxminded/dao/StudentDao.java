package ua.com.foxminded.dao;

import java.util.List;

import ua.com.foxminded.domain.Student;

public interface StudentDao {
//    void drop();
//    void create();
    void insert(Student student);
    void insertCourses(Student student);
    void deleteById(int id);
    void deleteCourseById(int id);
    void deleteCourseByStudentIdAndCourseId(int studentId, int courseId);
    List<Student> selectAll();
    List<Student> selectByCourseName(String course);
    List<Student> selectAllCourses();
    List<String> selectCoursesByStudentId(int studentId);
}
