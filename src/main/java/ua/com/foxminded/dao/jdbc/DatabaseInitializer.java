package ua.com.foxminded.dao.jdbc;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import ua.com.foxminded.dao.ConnectionManager;

public class DatabaseInitializer {

    private static final String DROP_GROUPS = "DROP TABLE IF EXISTS groups CASCADE";
    private static final String CREATE_GROUPS = "CREATE TABLE groups(group_id serial PRIMARY KEY, group_name text)";
    private static final String DROP_COURSES = "DROP TABLE IF EXISTS courses CASCADE";
    private static final String CREATE_COURSES = "CREATE TABLE courses"
            + "(course_id serial PRIMARY KEY, course_name text, course_description text)";
    private static final String DROP_STUDENTS = "DROP TABLE IF EXISTS students CASCADE;";
    private static final String CREATE_STUDENTS = "CREATE TABLE students (student_id serial PRIMARY KEY, "
            + "group_id integer REFERENCES groups(group_id), first_name text, last_name text);";
    private static final String DROP_STUDENTS_COURSES = "DROP TABLE IF EXISTS students_courses CASCADE";
    private static final String CREATE_STUDENTS_COURSES = "CREATE TABLE students_courses (id serial PRIMARY KEY, "
            + "student_id integer REFERENCES students(student_id) ON DELETE CASCADE, "
            + "course_id integer REFERENCES courses(course_id) ON DELETE CASCADE)";

    private ConnectionManager connectionManager = new ConnectionManager();

    public DatabaseInitializer() {
    }

    private Connection getConnection() throws SQLException, IOException {
        return connectionManager.getConnection();
    }

    public void dropGroups() throws SQLException, IOException {
        try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {
            statement.executeUpdate(DROP_GROUPS);
        }
    }

    public void createGroups() throws SQLException, IOException {
        try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {
            statement.executeUpdate(CREATE_GROUPS);
        }
    }

    public void dropCourses() throws SQLException, IOException {
        try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {
            statement.executeUpdate(DROP_COURSES);
        }
    }

    public void createCourses() throws SQLException, IOException {
        try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {
            statement.executeUpdate(CREATE_COURSES);
        }
    }

    public void dropStudents() throws SQLException, IOException {
        try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {
            statement.executeUpdate(DROP_STUDENTS);
        }
    }

    public void createStudents() throws SQLException, IOException {
        try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {
            statement.executeUpdate(CREATE_STUDENTS);
        }
    }

    public void dropStudentsCourses() throws SQLException, IOException {
        try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {
            statement.executeUpdate(DROP_STUDENTS_COURSES);
        }
    }

    public void createStudentsCourses() throws SQLException, IOException {
        try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {
            statement.executeUpdate(CREATE_STUDENTS_COURSES);
        }
    }
}
