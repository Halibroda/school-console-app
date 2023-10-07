package ua.com.foxminded.dao.jdbc;

import java.sql.Statement;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import ua.com.foxminded.dao.ConnectionManager;
import ua.com.foxminded.dao.StudentDao;
import ua.com.foxminded.domain.Student;

public class JdbcStudentDao implements StudentDao {

    private static final String HYPHEN = "-";

    private static final String INSERT_WITH_GROUP = "INSERT INTO students(first_name, last_name, group_id) VALUES (?, ?, ?)";
    private static final String INSERT = "INSERT INTO students(first_name, last_name) VALUES (?, ?)";
    private static final String INSERT_COURSES = "INSERT INTO students_courses (student_id, course_id) VALUES (%s, %s);";
    private static final String DELETE = "DELETE FROM students WHERE student_id = ?";
    private static final String DELETE_COURSE = "DELETE FROM students_courses WHERE id = ?";
    private static final String DELETE_BY_STUDENT_AND_COURSE = "DELETE FROM students_courses WHERE student_id = ? AND course_id = ?";
    private static final String SELECT = "SELECT * from students";
    private static final String SELECT_BY_COURSE_NAME = "SELECT CONCAT(first_name, ' ', last_name) AS full_name, "
            + "course_name from students_courses "
            + "JOIN students ON students.student_id = students_courses.student_id "
            + "JOIN courses ON courses.course_id = students_courses.course_id "
            + "WHERE course_name = ?";
    private static final String SELECT_ALL_COURSES = "SELECT id, students_courses.student_id, "
            + "CONCAT(first_name, ' ', last_name) AS full_name, "
            + "students_courses.course_id, course_name from students_courses "
            + "JOIN students ON students.student_id = students_courses.student_id "
            + "JOIN courses ON courses.course_id = students_courses.course_id";
    private static final String SELECT_COURSES_BY_STUDENT = "SELECT id, CONCAT(first_name, ' ', last_name) AS full_name, "
            + "courses.course_id, course_name FROM students_courses "
            + "JOIN students ON students.student_id = students_courses.student_id "
            + "JOIN courses ON courses.course_id = students_courses.course_id "
            + "WHERE students_courses.student_id = ?";

    private ConnectionManager connectionManager = new ConnectionManager();

    public JdbcStudentDao() {
    }

    private Connection getConnection() throws SQLException, IOException {
        return connectionManager.getConnection();
    }

//    public void drop() {
//        try {
//            Connection connection = getConnection();
//            Statement statement = connection.createStatement();
//            statement.executeUpdate("DROP TABLE IF EXISTS students CASCADE;"
//                    + "DROP TABLE IF EXISTS students_courses CASCADE");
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
//            statement.executeUpdate("CREATE TABLE students (student_id serial PRIMARY KEY, "
//                    + "group_id integer REFERENCES groups(group_id), first_name text, last_name text);"
//                    + "CREATE TABLE students_courses (id serial PRIMARY KEY, "
//                    + "student_id integer REFERENCES students(student_id) ON DELETE CASCADE, "
//                    + "course_id integer REFERENCES courses(course_id))");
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

    public void insert(Student student) {
        try {
            Connection connection = getConnection();
            PreparedStatement preparedStatement = null;
            if (student.getGroupId() != 0) {
                preparedStatement = connection.prepareStatement(INSERT_WITH_GROUP);
                preparedStatement.setInt(3, student.getGroupId());
            } else {
                preparedStatement = connection.prepareStatement(INSERT);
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

    public void insertCourses(Student student) {
        try {
            Connection connection = getConnection();
            List<Integer> courseIds = student.getCourseIds();
            int studentId = student.getId();
            String statementString = courseIds.stream()
                    .map(courseId -> String.format(INSERT_COURSES, studentId, courseId))
                    .collect(Collectors.joining("\n"));
            PreparedStatement preparedStatement = connection.prepareStatement(statementString);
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

    public void deleteCourseById(int id) {
        try {
            Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(DELETE_COURSE);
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

    public void deleteCourseByStudentIdAndCourseId(int studentId, int courseId) {
        try {
            Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(DELETE_BY_STUDENT_AND_COURSE);
            preparedStatement.setInt(1, studentId);
            preparedStatement.setInt(2, courseId);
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
            String header = " ID |G ID|First Name|Last Name";
            System.out.println(header);
            System.out.println(String.join("", Collections.nCopies(header.length() - 1, HYPHEN)));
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
            Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BY_COURSE_NAME);
            preparedStatement.setString(1, courseName);
            ResultSet resultSet = preparedStatement.executeQuery();
            String header = "      Full name      |Course";
            System.out.println(header);
            System.out.println(String.join("", Collections.nCopies(header.length() - 1, HYPHEN)));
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

    public void selectAllCourses() {
        try {
            Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_COURSES);
            ResultSet resultSet = preparedStatement.executeQuery();
            String header = " ID |SID|      Full name      |GID|Course";
            System.out.println(header);
            System.out.println(String.join("", Collections.nCopies(header.length() - 1, HYPHEN)));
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

    public void selectCoursesByStudentId(int studentId) {
        try {
            Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(SELECT_COURSES_BY_STUDENT);
            preparedStatement.setInt(1, studentId);
            ResultSet resultSet = preparedStatement.executeQuery();
            String header = " ID |      Full name      |CID|Course";
            System.out.println(header);
            System.out.println(String.join("", Collections.nCopies(header.length() - 1, HYPHEN)));
            while (resultSet.next()) {
                System.out.printf("%-4s|%-21s|%-3s|%s %n", resultSet.getString(1), resultSet.getString(2),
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
}
