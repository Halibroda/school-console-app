package ua.com.foxminded;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StatementManager {
    
    private Connection connection;
    
    public StatementManager(Connection connection) {
        this.connection = connection;
    }
    
    public void dropExistingTables() throws SQLException {
        String dropGroupsQuery = "DROP TABLE IF EXISTS school.groups";
        String dropStudentsQuery = "DROP TABLE IF EXISTS school.students";
        String dropCoursesQuery = "DROP TABLE IF EXISTS school.courses";
        executeUpdate(dropGroupsQuery);
        executeUpdate(dropStudentsQuery);
        executeUpdate(dropCoursesQuery);
    }

    public void createTables() throws SQLException {
        String dropGroupsQuery = "CREATE TABLE school.groups" + "(group_id serial PRIMARY KEY, group_name text)";
        String dropStudentsQuery = "CREATE TABLE school.students"
                + "(student_id serial PRIMARY KEY, group_id integer, first_name text, last_name text)";
        String dropCoursesQuery = "CREATE TABLE school.courses"
                + "(course_id serial PRIMARY KEY, course_name text, course_description text)";
        executeUpdate(dropGroupsQuery);
        executeUpdate(dropStudentsQuery);
        executeUpdate(dropCoursesQuery);
    }
    
    public void insertCourse(String course) throws SQLException {
        executeUpdate(String.format("INSERT INTO school.courses (course_name) VALUES (%s)", course));
    }
    
    public void insertCourse(String course, String description) throws SQLException {
        executeUpdate(String.format("INSERT INTO school.courses (course_name, course_description) VALUES (%s, %s)", course, description));
    }
    
    public void insertGroup(String group) throws SQLException {
        executeUpdate(String.format("INSERT INTO school.groups (group_name) VALUES ('%s')", group));
    }
    
    public void insertStudent(String groupId, String firstName, String lastName) throws SQLException {
        executeUpdate(String.format("INSERT INTO school.students (group_id, first_name, last_name) VALUES (%s, %s, %s)", groupId, firstName, lastName));
    }
    
    private int executeUpdate(String query) throws SQLException {
        Statement statement = connection.createStatement();
        return statement.executeUpdate(query);
    }
}
