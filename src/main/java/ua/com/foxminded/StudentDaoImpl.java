package ua.com.foxminded;

import java.sql.*;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class StudentDaoImpl implements StudentDao {
    
    private static final String HYPHEN = "-";

    Connection connection = null;
    PreparedStatement preparedStatement = null;
    Statement statement = null;
    ResultSet resultSet = null;

    public StudentDaoImpl() {
    }

    private Connection getConnection() throws SQLException {
        return ConnectionManager.getInstance().getConnection();
    }

    public void drop() {
        try {
            connection = getConnection();
            statement = connection.createStatement();
            statement.executeUpdate("DROP TABLE IF EXISTS school.students CASCADE;"
                    + "DROP TABLE IF EXISTS school.students_courses CASCADE");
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
                    + "group_id integer REFERENCES school.groups(group_id), first_name text, last_name text);"
                    + "CREATE TABLE school.students_courses (id serial PRIMARY KEY, "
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

    public void insert(Student student) {
        try {
            connection = getConnection();
            if (student.getGroupId() != 0) {
                preparedStatement = connection.prepareStatement(
                        "INSERT INTO school.students(first_name, last_name, group_id) VALUES (?, ?, ?)");
                preparedStatement.setInt(3, student.getGroupId());
            } else {
                preparedStatement = connection
                        .prepareStatement("INSERT INTO school.students(first_name, last_name) VALUES (?, ?)");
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
            connection = getConnection();
            List<Integer> courseIds = student.getCourseIds();
            int studentId = student.getId();
            String statementString = courseIds.stream()
                    .map(courseId -> String.format("INSERT INTO school.students_courses (student_id, course_id) VALUES (%s, %s);", studentId, courseId))
                    .collect(Collectors.joining("\n"));
            preparedStatement = connection.prepareStatement(statementString);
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

    public void deleteCourseById(int id) {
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

    public void deleteCourseByStudentIdAndCourseId(int studentId, int courseId) {
        try {
            connection = getConnection();
            preparedStatement = connection
                    .prepareStatement("DELETE FROM school.students_courses WHERE student_id = ? AND course_id = ?");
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
            connection = getConnection();
            preparedStatement = connection.prepareStatement("SELECT * from school.students");
            resultSet = preparedStatement.executeQuery();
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
            connection = getConnection();
            preparedStatement = connection.prepareStatement("SELECT CONCAT(first_name, ' ', last_name) AS full_name, "
                    + "course_name from school.students_courses "
                    + "JOIN school.students ON school.students.student_id = school.students_courses.student_id "
                    + "JOIN school.courses ON school.courses.course_id = school.students_courses.course_id "
                    + "WHERE course_name = ?");
            preparedStatement.setString(1, courseName);
            resultSet = preparedStatement.executeQuery();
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
            connection = getConnection();
            preparedStatement = connection.prepareStatement("SELECT id, school.students_courses.student_id, "
                    + "CONCAT(first_name, ' ', last_name) AS full_name, "
                    + "school.students_courses.course_id, course_name from school.students_courses "
                    + "JOIN school.students ON school.students.student_id = school.students_courses.student_id "
                    + "JOIN school.courses ON school.courses.course_id = school.students_courses.course_id");
            resultSet = preparedStatement.executeQuery();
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
            connection = getConnection();
            preparedStatement = connection
                    .prepareStatement("SELECT id, CONCAT(first_name, ' ', last_name) AS full_name, "
                            + "school.courses.course_id, course_name FROM school.students_courses "
                            + "JOIN school.students ON school.students.student_id = school.students_courses.student_id "
                            + "JOIN school.courses ON school.courses.course_id = school.students_courses.course_id "
                            + "WHERE school.students_courses.student_id = ?");
            preparedStatement.setInt(1, studentId);
            resultSet = preparedStatement.executeQuery();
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
