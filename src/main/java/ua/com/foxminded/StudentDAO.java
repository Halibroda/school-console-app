package ua.com.foxminded;

import java.sql.*;

public class StudentDAO implements StudentDAOInterface {

    Connection connection = null;
    PreparedStatement preparedStatement = null;
    Statement statement = null;
    ResultSet resultSet = null;

    public StudentDAO() {

    }

    private Connection getConnection() throws SQLException {
        return ConnectionManager.getInstance().getConnection();
    }

    public void drop() {
        try {
            connection = getConnection();
            statement = connection.createStatement();
            statement.executeUpdate("DROP TABLE IF EXISTS school.students CASCADE");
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
            statement.executeUpdate("CREATE TABLE school.students (student_id serial PRIMARY KEY, "
                    + "group_id integer REFERENCES school.groups(group_id), first_name text, last_name text)");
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

    public void insert(Student student) {
        try {
            connection = getConnection();
            if (student.getGroupId() != 0) {
                preparedStatement = connection.prepareStatement("INSERT INTO school.students "
                        + "(first_name, last_name, group_id) VALUES (?, ?, ?)");
                preparedStatement.setInt(3, student.getGroupId());
            } else {
                preparedStatement = connection.prepareStatement("INSERT INTO school.students "
                        + "(first_name, last_name) VALUES (?, ?)");
            }
            preparedStatement.setString(1, student.getFirstName());
            preparedStatement.setString(2, student.getLastName());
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
            preparedStatement = connection.prepareStatement("DELETE FROM school.students WHERE student_id = ?");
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
            preparedStatement = connection.prepareStatement("SELECT * from school.students");
            resultSet = preparedStatement.executeQuery();
            System.out.println(" ID |G ID|First Name|Last Name");
            System.out.println("----------------------------------");
            while (resultSet.next()) {
                System.out.printf("%-4s|%-4s|%-10s|%s %n", resultSet.getString(1), resultSet.getString(2),
                        resultSet.getString(3), resultSet.getString(4));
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
    
    public void selectByCourseName(String courseName) {
        try {
            connection = getConnection();
            preparedStatement = connection.prepareStatement("SELECT CONCAT(first_name, ' ', last_name) AS full_name, "
                    + "course_name from school.students_courses "
                    + "JOIN school.students ON school.students.student_id = school.students_courses.student_id "
                    + "JOIN school.courses ON school.courses.course_id = school.students_courses.course_id "
                    + "WHERE course_name = ?");
            preparedStatement.setString(1, courseName);
            resultSet = preparedStatement.executeQuery();
            System.out.println("      Full name      |Course");
            System.out.println("----------------------------");
            while (resultSet.next()) {
                System.out.printf("%-21s|%s %n", resultSet.getString(1), resultSet.getString(2));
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
