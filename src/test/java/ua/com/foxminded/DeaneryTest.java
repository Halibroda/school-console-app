package ua.com.foxminded;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
import ua.com.foxminded.dao.GroupDao;
import ua.com.foxminded.dao.StudentDao;
import ua.com.foxminded.dao.jdbc.DatabaseInitializer;
import ua.com.foxminded.dao.jdbc.JdbcCourseDao;
import ua.com.foxminded.dao.jdbc.JdbcGroupDao;
import ua.com.foxminded.dao.jdbc.JdbcStudentDao;
import ua.com.foxminded.domain.Deanery;
import ua.com.foxminded.domain.Student;

class DeaneryTest {

    private DatabaseInitializer databaseInitializer = new DatabaseInitializer();
    private Deanery deanery = new Deanery();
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
        IDataSet dataSet = new FlatXmlDataSetBuilder().build(getClass().getClassLoader().getResourceAsStream("courses.xml"));
        DatabaseConfig dbConfig = dbUnitConn.getConfig();
        dbConfig.setProperty(DatabaseConfig.FEATURE_CASE_SENSITIVE_TABLE_NAMES, true);
        dbConfig.setProperty(DatabaseConfig.FEATURE_BATCHED_STATEMENTS, true);
        dbConfig.setProperty(DatabaseConfig.FEATURE_ALLOW_EMPTY_FIELDS, true);
        dbConfig.setProperty(DatabaseConfig.PROPERTY_DATATYPE_FACTORY, new H2DataTypeFactory());
        DatabaseOperation.CLEAN_INSERT.execute(dbUnitConn, dataSet);
    }
    
    @Test
    void generateStudents_studentNumberInGroups_studentNumberMoreThanTenLessThenThirty() throws IOException, SQLException  {
        databaseInitializer.dropStudents();
        databaseInitializer.createStudents();
        deanery.generateStudents();
        StudentDao StudentDao = new JdbcStudentDao();
        List<Student> students = StudentDao.selectAll();
        int groupId = 1;
        int studentsInGroup = 0;
        for (Student student : students) {
            int studentGroupId = student.getGroupId();
            if (groupId == studentGroupId) {
                studentsInGroup++;
            } else {
                System.out.println(studentGroupId);
                assertFalse(studentsInGroup < 10, "Group with id " + groupId + " is enrolled in less then 10 students");
                assertFalse(studentsInGroup > 30, "Group with id " + groupId + " is enrolled in more then 30 students");
                groupId = studentGroupId;
                studentsInGroup = 1;
            }
        }
        assertTrue(true);
    }
    
    @Test
    void generateGroups_numberOfGroups_lessThenElevenGroups() throws IOException, SQLException  {
        databaseInitializer.dropGroups();
        databaseInitializer.createGroups();
        deanery.generateGroups();
        GroupDao groupDao = new JdbcGroupDao();
        int actualNumberOfGroups = groupDao.selectAll().size();
        assertTrue(actualNumberOfGroups < 11, "Number of courses should be ten");
    }

    @Test
    void generateCourses_numberOfCourses_tenCourses() throws IOException, SQLException  {
        databaseInitializer.dropCourses();
        databaseInitializer.createCourses();
        deanery.generateCourses();
        CourseDao courseDao = new JdbcCourseDao();
        int actualNumberOfCourses = courseDao.selectAll().size();
        assertEquals(10, actualNumberOfCourses, "Number of courses should be ten");
    }
    
    @Test
    void generateStudents_numberOfStudents_twoHundredStudents() throws IOException, SQLException  {
        databaseInitializer.dropStudents();
        databaseInitializer.createStudents();
        deanery.generateStudents();
        StudentDao StudentDao = new JdbcStudentDao();
        int actualNumberOfStudents = StudentDao.selectAll().size();
        assertEquals(200, actualNumberOfStudents, "Number of students should be 200");
    }

    @Test
    void generateStudentsCourses_numberOfStudentCourses_lessThanFour() throws IOException, SQLException  {
        databaseInitializer.dropCourses();
        databaseInitializer.createCourses();
        databaseInitializer.dropStudents();
        databaseInitializer.createStudents();
        databaseInitializer.dropStudentsCourses();
        databaseInitializer.createStudentsCourses();
        deanery.generateCourses();
        deanery.generateStudents();
        deanery.generateStudentsCourses();
        StudentDao StudentDao = new JdbcStudentDao();
        List<Student> students = StudentDao.selectAll();
        for (Student student : students) {
            int id = student.getId();
            int numberOfCourses = StudentDao.selectCoursesByStudentId(id).size();
            assertFalse(numberOfCourses > 3, "Student with id " + id + " is enrolled in more than 3 courses");
        }
        assertTrue(true);
    }
    
    @Test
    void generateStudentsCourses_numberOfStudents_twoHundredStudents() throws IOException, SQLException  {
        databaseInitializer.dropCourses();
        databaseInitializer.createCourses();
        databaseInitializer.dropStudents();
        databaseInitializer.createStudents();
        databaseInitializer.dropStudentsCourses();
        databaseInitializer.createStudentsCourses();
        deanery.generateCourses();
        deanery.generateStudents();
        deanery.generateStudentsCourses();
        StudentDao StudentDao = new JdbcStudentDao();
        int actualNumberOfStudents = StudentDao.selectAll().size();
        assertEquals(200, actualNumberOfStudents, "Number of students should be 200");
    }
}
