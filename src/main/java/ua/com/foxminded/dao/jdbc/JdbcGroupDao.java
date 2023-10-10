package ua.com.foxminded.dao.jdbc;

import java.sql.Statement;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import ua.com.foxminded.dao.ConnectionManager;
import ua.com.foxminded.dao.GroupDao;
import ua.com.foxminded.domain.Course;
import ua.com.foxminded.domain.Group;

public class JdbcGroupDao implements GroupDao {

    private static final String HYPHEN = "-";

    private static final String INSERT = "INSERT INTO groups (group_name) VALUES (?)";
    private static final String DELETE = "DELETE FROM groups WHERE id = ?";
    private static final String SELECT = "SELECT * from groups";
    private static final String SELECT_BY_STUDENT_NUMBER = "SELECT group_name, COUNT(student_id) FROM groups "
            + "RIGHT JOIN students ON groups.group_id = students.group_id "
            + "GROUP BY group_name HAVING COUNT(student_id) < ?";

    private ConnectionManager connectionManager = new ConnectionManager();

    public JdbcGroupDao() {

    }

    private Connection getConnection() throws SQLException, IOException {
        return connectionManager.getConnection();
    }

    public void insert(Group group) throws IOException, SQLException {
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(INSERT)) {
            preparedStatement.setString(1, group.getName());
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

    public List<Group> selectAll() throws IOException, SQLException{
        List<Group> groups = new ArrayList<>();
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SELECT)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Group group = new Group(resultSet.getInt(1), resultSet.getString(2));
                groups.add(group);
            }
        }
        return groups;
    }

    public List<Group> selectByNumberOfStudents(int numberOfStudents) throws IOException, SQLException {
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BY_STUDENT_NUMBER)){
            preparedStatement.setInt(1, numberOfStudents);
            ResultSet resultSet = preparedStatement.executeQuery();
            String header = "Group ID|Student Number";
            System.out.println(header);
            System.out.println(String.join("", Collections.nCopies(header.length() - 1, HYPHEN)));
            while (resultSet.next()) {
                System.out.printf("%-8s|%s %n", resultSet.getString(1), resultSet.getString(2));
            }
        }
        return null;//TODO rewrite output, add group name, think about type
    }
}
