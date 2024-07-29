package ua.com.foxminded;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.dbunit.database.DatabaseConfig;
import org.dbunit.database.DatabaseConnection;
import org.dbunit.dataset.IDataSet;
import org.dbunit.dataset.xml.FlatXmlDataSetBuilder;
import org.dbunit.ext.h2.H2DataTypeFactory;
import org.dbunit.operation.DatabaseOperation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ua.com.foxminded.dao.GroupDao;
import ua.com.foxminded.dao.jdbc.DatabaseInitializer;
import ua.com.foxminded.dao.jdbc.JdbcGroupDao;
import ua.com.foxminded.domain.Group;

class JdbcGroupDaoTest {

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
        DBInit.createGroups();
        DBInit.createStudents();
        IDataSet groupsDataSet = new FlatXmlDataSetBuilder().build(getClass().getClassLoader().getResourceAsStream("courses.xml"));
        IDataSet studentsDataSet = new FlatXmlDataSetBuilder().build(getClass().getClassLoader().getResourceAsStream("students.xml"));
        DatabaseConfig dbConfig = dbUnitConn.getConfig();
        dbConfig.setProperty(DatabaseConfig.FEATURE_CASE_SENSITIVE_TABLE_NAMES, true);
        dbConfig.setProperty(DatabaseConfig.FEATURE_BATCHED_STATEMENTS, true);
        dbConfig.setProperty(DatabaseConfig.FEATURE_ALLOW_EMPTY_FIELDS, true);
        dbConfig.setProperty(DatabaseConfig.PROPERTY_DATATYPE_FACTORY, new H2DataTypeFactory());
        DatabaseOperation.CLEAN_INSERT.execute(dbUnitConn, groupsDataSet);        
        DatabaseOperation.CLEAN_INSERT.execute(dbUnitConn, studentsDataSet);
    }
    
    @Test
    void insert_insertGroup_groupInserted() throws IOException, SQLException {
        DatabaseInitializer DBInit = new DatabaseInitializer();
        DBInit.createGroups();
        Group group = new Group("tGG-02");
        GroupDao groupDao = new JdbcGroupDao();
        groupDao.insert(group);
        List<Group> groups = groupDao.selectAll();
        boolean groupInserted = false;
        for (Group g : groups) {
            if (g.getName().equals(group.getName())) {
                groupInserted = true;
                break;
            }
        }
        assertTrue(groupInserted, "Course should have been inserted");
    }
    
    @Test
    void deleteById_deleteGroup_groupDeleted() throws IOException, SQLException {
        int groupIdToDelete = 1;
        GroupDao groupDao = new JdbcGroupDao();
        groupDao.deleteById(groupIdToDelete);
        List<Group> groups = groupDao.selectAll();
        boolean groupDeleted = true;
        for (Group g : groups) {
            if (g.getId() == groupIdToDelete) {
                groupDeleted = false;
                break;
            }
        }
        assertTrue(groupDeleted, "Course should have been deleted");
    }
    
    @Test
    void selectAll_showAllGroups_groupsShown() throws IOException, SQLException {
        GroupDao groupDao = new JdbcGroupDao();
        List<Group> groups = groupDao.selectAll();
        assertNotNull(groups, "List of courses should not be null");
    }
    
    @Test
    void selectByNumberOfStudents_showGroupsWithLessThanZeroStudents_noneGroupsShown() throws IOException, SQLException {
        GroupDao groupDao = new JdbcGroupDao();
        Map<String, Integer> numberOfStudentsPerGroup = groupDao.selectByNumberOfStudents(0);
        boolean isEmpty = numberOfStudentsPerGroup.entrySet().isEmpty();
        assertTrue(isEmpty, "Entry set must be empty");
    }
    
    @Test
    void selectByNumberOfStudents_showGroupsWithLessThanThirtyStudents_groupsShown() throws IOException, SQLException {
        GroupDao groupDao = new JdbcGroupDao();
        Map<String, Integer> numberOfStudentsPerGroup = groupDao.selectByNumberOfStudents(30);
        boolean isEmpty = numberOfStudentsPerGroup.entrySet().isEmpty();
        assertFalse(isEmpty, "Entry set must be filled");
    }
}
