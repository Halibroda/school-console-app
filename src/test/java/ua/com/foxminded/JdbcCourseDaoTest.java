package ua.com.foxminded;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import java.util.Properties;

import org.dbunit.database.DatabaseConfig;
import org.dbunit.database.DatabaseConnection;
import org.dbunit.dataset.IDataSet;
import org.dbunit.dataset.xml.FlatXmlDataSetBuilder;
import org.dbunit.ext.h2.H2DataTypeFactory;
import org.dbunit.operation.DatabaseOperation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ua.com.foxminded.dao.CourseDao;
import ua.com.foxminded.dao.jdbc.DatabaseInitializer;
import ua.com.foxminded.dao.jdbc.JdbcCourseDao;
import ua.com.foxminded.domain.Course;

class JdbcCourseDaoTest {

    private Connection connection;

    @BeforeEach
    protected void setUp() throws Exception {
        Properties properties = new Properties();
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("db.properties")) {
            properties.load(inputStream);
        }
        String url = properties.getProperty("jdbc.url");
        String username = properties.getProperty("jdbc.username");
        String password = properties.getProperty("jdbc.password");
        connection = DriverManager.getConnection(url, username, password);
        DatabaseConnection dbUnitConn = new DatabaseConnection(connection);
        DatabaseInitializer DBInit = new DatabaseInitializer();
        DBInit.createCourses();
        IDataSet dataSet = new FlatXmlDataSetBuilder().build(getClass().getClassLoader().getResourceAsStream("courses.xml"));
        DatabaseConfig dbConfig = dbUnitConn.getConfig();
        dbConfig.setProperty(DatabaseConfig.FEATURE_CASE_SENSITIVE_TABLE_NAMES, true);
        dbConfig.setProperty(DatabaseConfig.FEATURE_BATCHED_STATEMENTS, true);
        dbConfig.setProperty(DatabaseConfig.FEATURE_ALLOW_EMPTY_FIELDS, true);
        dbConfig.setProperty(DatabaseConfig.PROPERTY_DATATYPE_FACTORY, new H2DataTypeFactory());
        DatabaseOperation.CLEAN_INSERT.execute(dbUnitConn, dataSet);
    }

    @Test
    void insert_insertCourse_courseInserted() throws IOException, SQLException {
        Course course = new Course("Inserted Course");
        CourseDao courseDao = new JdbcCourseDao();
        courseDao.insert(course);
        List<Course> courses = courseDao.selectAll();
        boolean courseInserted = false;
        for (Course c : courses) {
            if (c.getName().equals(course.getName())) {
                courseInserted = true;
                break;
            }
        }
        assertTrue(courseInserted, "Course should have been inserted");
    }

    @Test
    void update_updateCourse_courseUpdated() throws IOException, SQLException {
        Course course = new Course("Test");
        CourseDao courseDao = new JdbcCourseDao();
        courseDao.insert(course);
        course.setDescription("Updated Test Course");
        courseDao.update(course);
        List<Course> courses = courseDao.selectAll();
        boolean courseUpdated = false;
        for (Course courseFromDB : courses) {
            if (courseFromDB.getName().equals(course.getName()) && courseFromDB.getDescription().equals(course.getDescription())) {
                courseUpdated = true;
                break;
            }
        }
        assertTrue(courseUpdated, "Course should have been updated");
    }

    @Test
    void deleteById_deleteCourse_courseDeleted() throws IOException, SQLException {
        int courseIdToDelete = 1;
        CourseDao courseDao = new JdbcCourseDao();
        courseDao.deleteById(courseIdToDelete);
        List<Course> courses = courseDao.selectAll();
        boolean courseDeleted = true;
        for (Course c : courses) {
            if (c.getId() == courseIdToDelete) {
                courseDeleted = false;
                break;
            }
        }
        assertTrue(courseDeleted, "Course should have been deleted");
    }

    @Test
    void selectAll_showAllCourses_coursesShown() throws IOException, SQLException {
        CourseDao courseDao = new JdbcCourseDao();
        List<Course> courses = courseDao.selectAll();
        assertNotNull(courses, "List of courses should not be null");
    }

}
