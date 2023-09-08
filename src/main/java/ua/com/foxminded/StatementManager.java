package ua.com.foxminded;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StatementManager {

    private Connection connection;

    public StatementManager() throws SQLException {
        this.connection = ConnectionManager.getInstance().getConnection();
        System.out.println("Connected");
    }

    public void dropExistingTables() throws SQLException {
//        String dropGroups = "DROP TABLE IF EXISTS school.groups CASCADE";
//        String dropStudents = "DROP TABLE IF EXISTS school.students CASCADE";
//        String dropCourses = "DROP TABLE IF EXISTS school.courses CASCADE";
        String dropStudentsCourses = "DROP TABLE IF EXISTS school.students_courses CASCADE";
//        executeUpdate(dropGroups);
//        executeUpdate(dropStudents);
//        executeUpdate(dropCourses);
        executeUpdate(dropStudentsCourses);

        System.out.println("Tables Dropped");
    }

    public void createTables() throws SQLException {
//        String createGroups = "CREATE TABLE school.groups" + "(group_id serial PRIMARY KEY, group_name text)";
//        String createStudents = "CREATE TABLE school.students"
//                + "(student_id serial PRIMARY KEY, group_id integer REFERENCES school.groups(group_id), first_name text, last_name text)";
//        String createCourses = "CREATE TABLE school.courses"
//                + "(course_id serial PRIMARY KEY, course_name text, course_description text)";
        String createStudentsCourses = "CREATE TABLE school.students_courses"
                + "(id serial PRIMARY KEY, student_id integer REFERENCES school.students(student_id), course_id integer REFERENCES school.courses(course_id))";
//        executeUpdate(createGroups);
//        executeUpdate(createStudents);
//        executeUpdate(createCourses);
        executeUpdate(createStudentsCourses);

        System.out.println("Tables Created");
    }

//    public void insertCourse(String course) throws SQLException {
//        executeUpdate(String.format("INSERT INTO school.courses (course_name) VALUES ('%s')", course));
//    }

//    public void insertCourse(String course, String description) throws SQLException {
//        executeUpdate(String.format("INSERT INTO school.courses (course_name, course_description) VALUES ('%s', '%s')",
//                course, description));
//    }

//    public void insertGroup(String group) throws SQLException {
//        executeUpdate(String.format("INSERT INTO school.groups (group_name) VALUES ('%s')", group));
//    }

//    public void insertStudent(int groupId, String firstName, String lastName) throws SQLException {
//        executeUpdate(
//                String.format("INSERT INTO school.students (group_id, first_name, last_name) VALUES ('%s', '%s', '%s')",
//                        groupId, firstName, lastName));
//    }
//
//    public void insertStudent(String firstName, String lastName) throws SQLException {
//        executeUpdate(String.format("INSERT INTO school.students (first_name, last_name) VALUES ('%s', '%s')",
//                firstName, lastName));
//    }

    public void insertStudentCourse(int studentId, int courseId) throws SQLException {
        executeUpdate(String.format("INSERT INTO school.students_courses (student_id, course_id) VALUES ('%s', '%s')",
                studentId, courseId));
    }
    
    public void deleteStudentById(int studentId) throws SQLException {
        executeUpdate(String.format("DELETE FROM school.students_courses WHERE student_id = %s",
                studentId));
//        executeUpdate(String.format("DELETE FROM school.students WHERE student_id = %s",
//                studentId));
    }
    
    public void deleteStudentCourseById(int id) throws SQLException {
        executeUpdate(String.format("DELETE FROM school.students_courses WHERE id = %s",
                id));
    }

    private int executeUpdate(String query) throws SQLException {
        Statement statement = connection.createStatement();
        return statement.executeUpdate(query);
    }
    
//    public void dataFromGroups() throws SQLException {
//        Statement statement = connection.createStatement();
//        ResultSet resultSet = statement.executeQuery("SELECT * from school.groups");
//        System.out.println(" ID |Group");
//        System.out.println("----------");
//        while (resultSet.next()) {
//            System.out.printf("%-4s|%s %n", resultSet.getString(1), resultSet.getString(2));
//
//        }
//        statement.cancel();
//    }

//    public void dataFromCourses() throws SQLException {
//        Statement statement = connection.createStatement();
//        ResultSet resultSet = statement.executeQuery("SELECT * from school.courses");
//        System.out.println(" ID |     Course     |Description");
//        System.out.println("---------------------------------");
//        while (resultSet.next()) {
//            System.out.printf("%-4s|%-16s|%s %n", resultSet.getString(1), resultSet.getString(2),
//                    resultSet.getString(3));
//        }
//        statement.cancel();
//    }

//    public void dataFromStudents() throws SQLException {
//        Statement statement = connection.createStatement();
//        ResultSet resultSet = statement.executeQuery("SELECT * from school.students");
//        System.out.println(" ID |G ID|First Name|Last Name");
//        System.out.println("----------------------------------");
//        while (resultSet.next()) {
//            System.out.printf("%-4s|%-4s|%-10s|%s %n", resultSet.getString(1), resultSet.getString(2),
//                    resultSet.getString(3), resultSet.getString(4));
//        }
//        statement.cancel();
//    }

    public void selectGroupsByStudentsNumber(int studentsNumber) throws SQLException {
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(String.format(
                "SELECT group_name, COUNT(student_id) FROM school.groups "
                + "RIGHT JOIN school.students ON school.groups.group_id = school.students.group_id "
                + "GROUP BY group_name HAVING COUNT(student_id) < %s", studentsNumber));
        System.out.println("Group ID|Student Number");
        System.out.println("-----------------------");
        while (resultSet.next()) {
            System.out.printf("%-8s|%s %n", resultSet.getString(1), resultSet.getString(2));
        }
        statement.cancel();
    }
    
    public void selectStudentsByCourse(String course) throws SQLException {
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(String.format(
                "SELECT CONCAT(first_name, ' ', last_name) AS full_name, course_name from school.students_courses "
                + "JOIN school.students ON school.students.student_id = school.students_courses.student_id "
                + "JOIN school.courses ON school.courses.course_id = school.students_courses.course_id "
                + "WHERE course_name = '%s'", course));
        System.out.println("      Full name      |Course");
        System.out.println("----------------------------");
        while (resultSet.next()) {
            System.out.printf("%-21s|%s %n", resultSet.getString(1), resultSet.getString(2));
        }
        statement.cancel();
    }
    
    public void selectStudentCoursesByStudentId(int studentId) throws SQLException {
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(String.format(
                "SELECT id, CONCAT(first_name, ' ', last_name) AS full_name, course_name from school.students_courses "
                + "JOIN school.students ON school.students.student_id = school.students_courses.student_id "
                + "JOIN school.courses ON school.courses.course_id = school.students_courses.course_id "
                + "WHERE school.students_courses.student_id = %s", studentId));
        System.out.println(" ID |      Full name      |Course");
        System.out.println("--------------------------------");
        while (resultSet.next()) {
            System.out.printf("%-4s|%-21s|%s %n", resultSet.getString(1), resultSet.getString(2), resultSet.getString(3));
        }
        System.out.println("---------------------------------");
        statement.cancel();
    }
}
