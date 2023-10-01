package ua.com.foxminded;

import java.sql.*;
import java.util.Collections;

public class CourseDaoImpl implements CourseDao {

    private static final String HYPHEN = "-";
    
    Connection connection = null;
    PreparedStatement preparedStatement = null;
    Statement statement = null;
    ResultSet resultSet = null;

    public CourseDaoImpl() {
        
    }

    private Connection getConnection() throws SQLException {
        return ConnectionManager.getInstance().getConnection();
    }

    public void drop() {
        try {
            connection = getConnection();
            statement = connection.createStatement();
            statement.executeUpdate("DROP TABLE IF EXISTS school.courses CASCADE");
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
            statement.executeUpdate("CREATE TABLE school.courses"
                    + "(course_id serial PRIMARY KEY, course_name text, course_description text)");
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

    public void insert(Course course) {
        try {
            connection = getConnection();
            preparedStatement = connection.prepareStatement("INSERT INTO school.courses (course_name) VALUES (?)");
            preparedStatement.setString(1, course.getName());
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

    public void update(Course course) {
        try {
            connection = getConnection();
            preparedStatement = connection
                    .prepareStatement("UPDATE school.courses " + "SET course_description = ? WHERE course_name = ?");
            preparedStatement.setString(1, course.getDescription());
            preparedStatement.setString(2, course.getName());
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
            preparedStatement = connection.prepareStatement("DELETE FROM school.courses WHERE id = ?");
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
            preparedStatement = connection.prepareStatement("SELECT * from school.courses");
            resultSet = preparedStatement.executeQuery();
            String header = " ID |     Course     |Description";
            System.out.println(header);
            System.out.println(String.join("", Collections.nCopies(header.length() - 1, HYPHEN)));
            while (resultSet.next()) {
                System.out.printf("%-4s|%-16s|%s %n", resultSet.getString(1), resultSet.getString(2),
                        resultSet.getString(3));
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
