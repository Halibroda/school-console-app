package ua.com.foxminded.dao.jdbc;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import ua.com.foxminded.dao.ConnectionManager;

public class DatabaseInitializer {

    private ConnectionManager connectionManager = new ConnectionManager();

    public DatabaseInitializer() {
    }

    private Connection getConnection() throws SQLException, IOException {
        return connectionManager.getConnection();
    }

    public void dropGroups() throws SQLException, IOException {
        try (Connection connection = getConnection();
                Statement statement = connection.createStatement()) {
            statement.executeUpdate("DROP TABLE IF EXISTS groups CASCADE");
        }
    }

    public void createGroups() throws SQLException, IOException {
        try (Connection connection = getConnection();
                Statement statement = connection.createStatement()) {
            statement.executeUpdate("CREATE TABLE groups(group_id serial PRIMARY KEY, group_name text)");
        } 
    }
    
    public void dropCourses() throws SQLException, IOException {
        try (Connection connection = getConnection();
                Statement statement = connection.createStatement()) {
            statement.executeUpdate("DROP TABLE IF EXISTS courses CASCADE");
        }
    }

    public void createCourses() throws SQLException, IOException {
        try (Connection connection = getConnection();
                Statement statement = connection.createStatement()) {
            statement.executeUpdate("CREATE TABLE courses"
                    + "(course_id serial PRIMARY KEY, course_name text, course_description text)");
        }
    }
    
    public void dropStudents() throws SQLException, IOException {
        try (Connection connection = getConnection();
                Statement statement = connection.createStatement()){
            statement.executeUpdate(
                    "DROP TABLE IF EXISTS students CASCADE;" + "DROP TABLE IF EXISTS students_courses CASCADE");
        }
    }

    public void createStudents() throws SQLException, IOException {
        try (Connection connection = getConnection();
                Statement statement = connection.createStatement()) {
            statement.executeUpdate("CREATE TABLE students (student_id serial PRIMARY KEY, "
                    + "group_id integer REFERENCES groups(group_id), first_name text, last_name text);"
                    + "CREATE TABLE students_courses (id serial PRIMARY KEY, "
                    + "student_id integer REFERENCES students(student_id) ON DELETE CASCADE, "
                    + "course_id integer REFERENCES courses(course_id))");
        }
    }
}
