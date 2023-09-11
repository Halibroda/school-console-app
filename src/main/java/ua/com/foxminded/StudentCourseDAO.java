package ua.com.foxminded;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentCourseDAO implements StudentCourseDAOInterface {

    Connection connection = null;
    PreparedStatement preparedStatement = null;
    Statement statement = null;
    ResultSet resultSet = null;

    public StudentCourseDAO() {

    }

    private Connection getConnection() throws SQLException {
        return ConnectionManager.getInstance().getConnection();
    }

    public void drop() {
        try {
            connection = getConnection();
            statement = connection.createStatement();
            statement.executeUpdate("DROP TABLE IF EXISTS school.students_courses CASCADE");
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
            statement.executeUpdate("CREATE TABLE school.students_courses (id serial PRIMARY KEY, "
                    + "student_id integer REFERENCES school.students(student_id) ON DELETE CASCADE, "
                    + "course_id integer REFERENCES school.courses(course_id))");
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

    public void insert(StudentCourse studentCourse) {
        try {
            connection = getConnection();
            preparedStatement = connection.prepareStatement("INSERT INTO school.students_courses (student_id, course_id) VALUES (?, ?)");
            preparedStatement.setInt(1, studentCourse.getStudentId());
            preparedStatement.setInt(2, studentCourse.getCourseId());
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
            preparedStatement = connection.prepareStatement("DELETE FROM school.students_courses WHERE id = ?");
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
    
    public void deleteByStudentCourse(StudentCourse studentCourse) {
        try {
            connection = getConnection();
            preparedStatement = connection.prepareStatement("DELETE FROM school.students_courses WHERE student_id = ? AND course_id = ?");
            preparedStatement.setInt(1, studentCourse.getStudentId());
            preparedStatement.setInt(2, studentCourse.getCourseId());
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

    public void deleteByStudentId(int id) {
        try {
            connection = getConnection();
            preparedStatement = connection.prepareStatement("DELETE FROM school.students_courses WHERE student_id = ?");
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
            preparedStatement = connection.prepareStatement("SELECT id, school.students_courses.student_id, "
                    + "CONCAT(first_name, ' ', last_name) AS full_name, "
                    + "school.students_courses.course_id, course_name from school.students_courses "
                    + "JOIN school.students ON school.students.student_id = school.students_courses.student_id "
                    + "JOIN school.courses ON school.courses.course_id = school.students_courses.course_id");
            resultSet = preparedStatement.executeQuery();
            System.out.println(" ID |SID|      Full name      |GID|Course");
            System.out.println("-----------------------------------------");
            while (resultSet.next()) {
                System.out.printf("%-4s|%-3s|%-21s|%-3s|%s %n", resultSet.getString(1), resultSet.getString(2),
                        resultSet.getString(3), resultSet.getString(4), resultSet.getString(5));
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
    
    public void selectByStudentId(int studentId) {
        try {
            connection = getConnection();
            preparedStatement = connection.prepareStatement("SELECT id, CONCAT(first_name, ' ', last_name) AS full_name, "
                    + "school.courses.course_id, course_name FROM school.students_courses "
                    + "JOIN school.students ON school.students.student_id = school.students_courses.student_id "
                    + "JOIN school.courses ON school.courses.course_id = school.students_courses.course_id "
                    + "WHERE school.students_courses.student_id = ?");
            preparedStatement.setInt(1, studentId);
            resultSet = preparedStatement.executeQuery();
            System.out.println(" ID |      Full name      |CID|Course");
            System.out.println("-------------------------------------");
            while (resultSet.next()) {
                System.out.printf("%-4s|%-21s|%-3s|%s %n", resultSet.getString(1), resultSet.getString(2), resultSet.getString(3), resultSet.getString(4));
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
