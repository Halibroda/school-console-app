package ua.com.foxminded;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.*;

import org.h2.jdbcx.JdbcConnectionPool;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import ua.com.foxminded.dao.CourseDao;
import ua.com.foxminded.dao.jdbc.JdbcCourseDao;
import ua.com.foxminded.domain.Course;

class CourseDaoImplTest {

    private static JdbcConnectionPool connectionPool;
    private static Connection connection;

    @BeforeAll
    public static void setUp() throws SQLException {
        connectionPool = JdbcConnectionPool.create("jdbc:h2:mem:test;DB_CLOSE_DELAY=-1", "user", "password");
        connection = connectionPool.getConnection();
        Statement statement = connection.createStatement();
        statement.execute("CREATE SCHEMA IF NOT EXISTS school");
        statement.execute("CREATE TABLE school.courses"
                + "(course_id serial PRIMARY KEY, course_name text, course_description text)");
    }

    @AfterAll
    public static void tearDown() throws SQLException {
        Statement statement = connection.createStatement();
        statement.execute("DROP SCHEMA IF EXISTS school CASCADE");
        connection.close();
        connectionPool.dispose();
    }
    
//    private static Connection connection;
//    
//    @BeforeAll
//    static void init() throws SQLException {
//        JdbcDataSource dataSource = new JdbcDataSource();
//        dataSource.setURL("jdbc:h2:mem:test;DB_CLOSE_DELAY=-1;MODE=PostgreSQL");
//        connection = dataSource.getConnection();
//        Statement statement = connection.createStatement();
//        statement.execute("CREATE SCHEMA IF NOT EXISTS school");
//        statement.execute("CREATE TABLE school.courses"
//                + "(course_id serial PRIMARY KEY, course_name text, course_description text)");
//    }
//    
//    @AfterAll
//    static void cleanup() throws SQLException {
//        Statement statement = connection.createStatement();
//        statement.execute("DROP SCHEMA IF EXISTS school CASCADE");
//        connection.close();
//    }
    
    @Test
    void drop_dropTable_tableDroped() {
        fail("Not yet implemented");
    }
    
    @Test
    void create_createTable_tableCreated() {
        fail("Not yet implemented");
    }
    
    @Test
    void insert_insertCourse_courseInserted() throws SQLException {
        Course course = new Course("Math");
        
        CourseDao courseDao = new JdbcCourseDao();
        courseDao.insert(course);
        
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("SELECT * FROM school.courses");
        resultSet.next();
        String courseName = resultSet.getString(1);
        assertEquals("Math", courseName);
    }
    
    @Test
    void update_updateCourse_courseUpdated() {
        fail("Not yet implemented");
    }
    
    @Test
    void deleteById_deleteCourse_courseDeleted() {
        fail("Not yet implemented");
    }
    
    @Test
    void selectAll_showAllCourses_coursesShown() {
        fail("Not yet implemented");
    }
}
