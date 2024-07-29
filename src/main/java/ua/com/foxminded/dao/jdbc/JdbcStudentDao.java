package ua.com.foxminded.dao.jdbc;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ua.com.foxminded.dao.ConnectionManager;
import ua.com.foxminded.dao.StudentDao;
import ua.com.foxminded.domain.Course;
import ua.com.foxminded.domain.Student;

public class JdbcStudentDao implements StudentDao {

    private static final String INSERT_WITH_GROUP = "INSERT INTO students(first_name, last_name, group_id) VALUES (?, ?, ?)";
    private static final String INSERT_WITH_NAME = "INSERT INTO students(first_name, last_name) VALUES (?, ?)";
    private static final String INSERT_COURSES = "INSERT INTO students_courses (student_id, course_id) VALUES (?, ?);";
    private static final String DELETE = "DELETE FROM students WHERE student_id = ?";
    private static final String DELETE_COURSE = "DELETE FROM students_courses WHERE id = ?";
    private static final String DELETE_BY_STUDENT_AND_COURSE = "DELETE FROM students_courses WHERE student_id = ? AND course_id = ?";
    private static final String SELECT = "SELECT * from students";
    private static final String SELECT_BY_COURSE_NAME = "SELECT CONCAT(first_name, ' ', last_name) AS full_name, "
            + "course_name from students_courses "
            + "JOIN students ON students.student_id = students_courses.student_id "
            + "JOIN courses ON courses.course_id = students_courses.course_id WHERE course_name = ?";
    private static final String SELECT_ALL_COURSES = "SELECT id, students_courses.student_id, "
            + "first_name, last_name, students_courses.course_id, course_name from students_courses "
            + "JOIN students ON students.student_id = students_courses.student_id "
            + "JOIN courses ON courses.course_id = students_courses.course_id";
    private static final String SELECT_COURSES_BY_STUDENT = "SELECT courses.course_id, course_name, course_description FROM students_courses "
            + "JOIN students ON students.student_id = students_courses.student_id "
            + "JOIN courses ON courses.course_id = students_courses.course_id "
            + "WHERE students_courses.student_id = ?";

    private ConnectionManager connectionManager = new ConnectionManager();

    public JdbcStudentDao() {
    }

    private Connection getConnection() throws SQLException, IOException {
        return connectionManager.getConnection();
    }

    public void insertWithName(Student student) throws SQLException, IOException {
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(INSERT_WITH_NAME);) {
            preparedStatement.setString(1, student.getFirstName());
            preparedStatement.setString(2, student.getLastName());
            preparedStatement.executeUpdate();
        }
    }

    public void insertWithGroup(Student student) throws SQLException, IOException {
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(INSERT_WITH_GROUP)) {
            preparedStatement.setInt(3, student.getGroupId());
            preparedStatement.setString(1, student.getFirstName());
            preparedStatement.setString(2, student.getLastName());
            preparedStatement.executeUpdate();
        }
    }

    public void insertCourse(int studentId, int courseId) throws SQLException, IOException {
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(INSERT_COURSES)) {
            preparedStatement.setInt(1, studentId);
            preparedStatement.setInt(2, courseId);
            preparedStatement.executeUpdate();
        }
    }

    public void deleteById(int id) throws SQLException, IOException {
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(DELETE)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        }
    }

    public void deleteCourseById(int id) throws SQLException, IOException {
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(DELETE_COURSE)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        }
    }

    public void deleteCourseByStudentIdAndCourseId(int studentId, int courseId) throws SQLException, IOException {
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(DELETE_BY_STUDENT_AND_COURSE)) {
            preparedStatement.setInt(1, studentId);
            preparedStatement.setInt(2, courseId);
            preparedStatement.executeUpdate();
        }
    }

    public List<Student> selectAll() throws SQLException, IOException {
        List<Student> students = new ArrayList<>();
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SELECT)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                students.add(new Student(resultSet.getInt(1), resultSet.getInt(2),
                        resultSet.getString(3), resultSet.getString(4)));
            }
        }
        return students;
    }

    public List<Student> selectByCourseName(String courseName) throws SQLException, IOException {
        List<Student> students = new ArrayList<>();
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BY_COURSE_NAME)) {
            preparedStatement.setString(1, courseName);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                students.add(new Student(resultSet.getString(1), resultSet.getString(2)));
            }
        }
        return students;
    }

    public Map<Student, Course> selectAllCourses() throws SQLException, IOException {
        Map<Student, Course> studentToCourse = new HashMap<>();
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_COURSES)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                studentToCourse.put(new Student(resultSet.getInt(2), resultSet.getString(3), resultSet.getString(4), resultSet.getInt(1)),
                        new Course(resultSet.getInt(5), resultSet.getString(6)));
            }
        }
        return studentToCourse;
    }

    public List<Course> selectCoursesByStudentId(int studentId) throws SQLException, IOException {
        List<Course> courses = new ArrayList<>();
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SELECT_COURSES_BY_STUDENT)) {
            preparedStatement.setInt(1, studentId);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                courses.add(new Course(resultSet.getInt(1), resultSet.getString(2), resultSet.getString(3)));
            }
        }
        return courses;
    }
}
