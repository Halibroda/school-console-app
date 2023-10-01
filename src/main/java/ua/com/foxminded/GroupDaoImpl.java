package ua.com.foxminded;

import java.sql.*;
import java.util.Collections;

public class GroupDaoImpl implements GroupDao {
    
    private static final String HYPHEN = "-";

    Connection connection = null;
    PreparedStatement preparedStatement = null;
    Statement statement = null;
    ResultSet resultSet = null;

    public GroupDaoImpl() {

    }

    private Connection getConnection() throws SQLException {
        return ConnectionManager.getInstance().getConnection();
    }

    public void drop() {
        try {
            connection = getConnection();
            statement = connection.createStatement();
            statement.executeUpdate("DROP TABLE IF EXISTS school.groups CASCADE");
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void create() {
        try {
            connection = getConnection();
            statement = connection.createStatement();
            statement.executeUpdate("CREATE TABLE school.groups(group_id serial PRIMARY KEY, group_name text)");
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public void insert(Group group) {
        try {
            connection = getConnection();
            preparedStatement = connection.prepareStatement("INSERT INTO school.groups (group_name) VALUES (?)");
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
            connection = getConnection();
            preparedStatement = connection.prepareStatement("DELETE FROM school.groups WHERE id = ?");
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
            connection = getConnection();
            preparedStatement = connection.prepareStatement("SELECT * from school.groups");
            resultSet = preparedStatement.executeQuery();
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
            connection = getConnection();
            preparedStatement = connection.prepareStatement("SELECT group_name, COUNT(student_id) FROM school.groups "
                    + "RIGHT JOIN school.students ON school.groups.group_id = school.students.group_id "
                    + "GROUP BY group_name HAVING COUNT(student_id) < ?");
            preparedStatement.setInt(1, numberOfStudents);
            resultSet = preparedStatement.executeQuery();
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
