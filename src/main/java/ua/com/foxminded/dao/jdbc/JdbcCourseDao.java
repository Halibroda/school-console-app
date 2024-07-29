package ua.com.foxminded.dao.jdbc;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ua.com.foxminded.dao.ConnectionManager;
import ua.com.foxminded.dao.CourseDao;
import ua.com.foxminded.domain.Course;

public class JdbcCourseDao implements CourseDao {

    private static final String INSERT = "INSERT INTO courses (course_name, course_description) VALUES (?, ?)";
    private static final String UPDATE = "UPDATE courses SET course_description = ? WHERE course_name = ?";
    private static final String DELETE = "DELETE FROM courses WHERE course_id = ?";
    private static final String SELECT = "SELECT * from courses";

    private ConnectionManager connectionManager = new ConnectionManager();

    public JdbcCourseDao() {

    }

    private Connection getConnection() throws SQLException, IOException {
        return connectionManager.getConnection();
    }

    public void insert(Course course) throws IOException, SQLException {
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(INSERT)) {
            preparedStatement.setString(1, course.getName());
            preparedStatement.setString(2, course.getDescription());
            preparedStatement.executeUpdate();
        }
    }

    public void update(Course course) throws IOException, SQLException {
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(UPDATE)) {
            preparedStatement.setString(1, course.getDescription());
            preparedStatement.setString(2, course.getName());
            preparedStatement.executeUpdate();
        }
    }

    public void deleteById(int id) throws IOException, SQLException {
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(DELETE)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        }
    }

    public List<Course> selectAll() throws IOException, SQLException {
        List<Course> courses = new ArrayList<>();
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SELECT)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Course course = new Course(resultSet.getInt(1), resultSet.getString(2), resultSet.getString(3));
                courses.add(course);
            }
        }
        return courses;
    }
}
