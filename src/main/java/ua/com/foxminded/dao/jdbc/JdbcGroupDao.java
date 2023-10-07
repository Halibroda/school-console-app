package ua.com.foxminded.dao.jdbc;

import java.sql.Statement;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;

import ua.com.foxminded.dao.ConnectionManager;
import ua.com.foxminded.dao.GroupDao;
import ua.com.foxminded.domain.Group;

public class JdbcGroupDao implements GroupDao {

    private static final String HYPHEN = "-";

    private static final String INSERT = "INSERT INTO school.groups (group_name) VALUES (?)";
    private static final String DELETE = "DELETE FROM school.groups WHERE id = ?";
    private static final String SELECT = "SELECT * from school.groups";
    private static final String SELECT_BY_STUDENT_NUMBER = "SELECT group_name, COUNT(student_id) FROM school.groups "
            + "RIGHT JOIN school.students ON school.groups.group_id = school.students.group_id "
            + "GROUP BY group_name HAVING COUNT(student_id) < ?";

    private ConnectionManager connectionManager = new ConnectionManager();

    public JdbcGroupDao() {

    }

    private Connection getConnection() throws SQLException, IOException {
        return connectionManager.getConnection();
    }

//    public void drop() {
//        try {
//            Connection connection = getConnection();
//            Statement statement = connection.createStatement();
//            statement.executeUpdate("DROP TABLE IF EXISTS school.groups CASCADE");
//        } catch (SQLException e) {
//            e.printStackTrace();
//        } finally {
//            try {
//                if (statement != null) {
//                    statement.close();
//                }
//                if (connection != null) {
//                    connection.close();
//                }
//            } catch (SQLException e) {
//                e.printStackTrace();
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
//    }
//
//    public void create() {
//        try {
//            Connection connection = getConnection();
//            Statement statement = connection.createStatement();
//            statement.executeUpdate("CREATE TABLE school.groups(group_id serial PRIMARY KEY, group_name text)");
//        } catch (SQLException e) {
//            e.printStackTrace();
//        } finally {
//            try {
//                if (statement != null) {
//                    statement.close();
//                }
//                if (connection != null) {
//                    connection.close();
//                }
//            } catch (SQLException e) {
//                e.printStackTrace();
//            }
//        }
//    }

    public void insert(Group group) {
        try {
            Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(INSERT);
            preparedStatement.setString(1, group.getName());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public void deleteById(int id) {
        try {
            Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(DELETE);
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public void selectAll() {
        try {
            Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(SELECT);
            ResultSet resultSet = preparedStatement.executeQuery();
            String header = " ID |Group";
            System.out.println(header);
            System.out.println(String.join("", Collections.nCopies(header.length() - 1, HYPHEN)));
            while (resultSet.next()) {
                System.out.printf("%-4s|%s %n", resultSet.getString(1), resultSet.getString(2));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public void selectByNumberOfStudents(int numberOfStudents) {
        try {
            Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BY_STUDENT_NUMBER);
            preparedStatement.setInt(1, numberOfStudents);
            ResultSet resultSet = preparedStatement.executeQuery();
            String header = "Group ID|Student Number";
            System.out.println(header);
            System.out.println(String.join("", Collections.nCopies(header.length() - 1, HYPHEN)));
            while (resultSet.next()) {
                System.out.printf("%-8s|%s %n", resultSet.getString(1), resultSet.getString(2));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
