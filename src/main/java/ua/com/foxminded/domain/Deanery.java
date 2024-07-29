package ua.com.foxminded.domain;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import ua.com.foxminded.dao.CourseDao;
import ua.com.foxminded.dao.GroupDao;
import ua.com.foxminded.dao.jdbc.DatabaseInitializer;
import ua.com.foxminded.dao.jdbc.JdbcCourseDao;
import ua.com.foxminded.dao.jdbc.JdbcGroupDao;
import ua.com.foxminded.dao.jdbc.JdbcStudentDao;
import ua.com.foxminded.ui.DataFormatter;
import ua.com.foxminded.dao.StudentDao;

public class Deanery {

    private static final List<String> COURSES = Arrays.asList("Math", "Biology", "History", "Psychology",
            "Computer Science", "Physics", "Chemistry", "English", "Geography", "Algebra");
    private static final List<String> COURSES_DESCRIPTION = Arrays.asList("https://meet.google.com/whz-nwzu-use",
            "https://us04web.zoom.us/j/9807992751?pwd=9wptej7DyMI44KAAblE1LFRiCzPw0C.1",
        "",
        "Lecture hall 2345",
        "Ivan Ivanov, room 6238",
        "https://iq.vntu.edu.ua/method/by2.php?card_id=58653",
        "https://meet.google.com/awe-fdge-nhj",
        "https://meet.google.com/bgr-adsf-ase",
        "https://meet.google.com/ugn-ager-sdf",
        "https://meet.google.com/grd-tyjt-yuj");
    private static final List<String> FIRST_NAMES = Arrays.asList("Caleb", "Grant", "Shaun", "Jamir", "Gordon",
            "Nicholas", "Matthias", "Kelton", "Grayson", "Brendan", "Fiona", "Katrina", "Jessie", "Destinee", "Maia",
            "Shannon", "Deja", "Carmen", "Carley", "Heidi");
    private static final List<String> LAST_NAMES = Arrays.asList("Lynn", "Kaufman", "Compton", "Hunter", "Wheeler",
            "Rich", "Adams", "Ayers", "Gross", "Gillespie", "Kane", "Mcknight", "Monroe", "Lewis", "Mosley", "Anthony",
            "Grimes", "Schaefer", "Anderson", "Hodge");
    private static final int NUMBER_OF_GROUPS = 10;
    private static final int NUMBER_OF_STUDENTS = 200;
    private static final int MIN_STUDENTS_PER_GROUP = 10;
    private static final int MAX_STUDENTS_PER_GROUP = 30;
    private static final int MAX_COURSES_PER_STUDENT = 3;

    private DatabaseInitializer databaseInitializer = new DatabaseInitializer();
    private DataFormatter formatter = new DataFormatter();

    static Random random = new Random();

    public Deanery() {

    }

    public void generateGroups() throws SQLException, IOException {
        databaseInitializer.createGroups();
        GroupDao groupDao = new JdbcGroupDao();
        int numberOfLetters = 26;
        int numberOfDigits = 10;
        for (int i = 0; i < NUMBER_OF_GROUPS; i++) {
            Group group = new Group(Character.toString((char) (random.nextInt(numberOfLetters) + 'A'))
                    + Character.toString((char) (random.nextInt(numberOfLetters) + 'A')) + "-"
                    + Integer.toString(random.nextInt(numberOfDigits))
                    + Integer.toString(random.nextInt(numberOfDigits)));
            groupDao.insert(group);
        }
        System.out.println(formatter.formatGroups(groupDao.selectAll()));
    }

    /*public void generateCourses() throws SQLException, IOException {
        databaseInitializer.createCourses();
        CourseDao courseDao = new JdbcCourseDao();
        for (String courseName : COURSES) {
            Course course = new Course(courseName);
            courseDao.insert(course);
        }
        System.out.println(formatter.formatCourses(courseDao.selectAll()));
    }*/

    public void generateCourses() throws SQLException, IOException {
        databaseInitializer.createCourses();
        CourseDao courseDao = new JdbcCourseDao();
        for (int i = 0; i < COURSES.size();i++) {
            String courseName = COURSES.get(i);
            String courseDescription = COURSES_DESCRIPTION.get(i);
            Course course = new Course(courseName, courseDescription);
            courseDao.insert(course);
        }
        System.out.println(formatter.formatCourses(courseDao.selectAll()));
    }

    public void generateStudents() throws SQLException, IOException {
        databaseInitializer.createStudents();
        StudentDao studentDao = new JdbcStudentDao();
        int remainingStudents = NUMBER_OF_STUDENTS;
        int minStudentsAtLastIteration = MIN_STUDENTS_PER_GROUP * 2;
        int minStudentsAtPrelastIteration = MIN_STUDENTS_PER_GROUP + MAX_STUDENTS_PER_GROUP;
        for (int groupId = 1; groupId <= NUMBER_OF_GROUPS; groupId++) {
            int groupSize = random.nextInt(MAX_STUDENTS_PER_GROUP - MIN_STUDENTS_PER_GROUP + 1)
                    + MIN_STUDENTS_PER_GROUP;
            if (remainingStudents < minStudentsAtLastIteration) {
                groupSize = remainingStudents;
            } else if (remainingStudents >= minStudentsAtLastIteration
                    && remainingStudents < minStudentsAtPrelastIteration) {
                groupSize = random.nextInt(remainingStudents - minStudentsAtLastIteration) + MIN_STUDENTS_PER_GROUP;
            }
            for (int i = 0; i < groupSize; i++) {
                Student student = new Student(FIRST_NAMES.get(random.nextInt(FIRST_NAMES.size())),
                        LAST_NAMES.get(random.nextInt(LAST_NAMES.size())));
                student.setGroupId(groupId);
                studentDao.insertWithGroup(student);
                remainingStudents--;
            }
        }
        for (int i = 0; i < remainingStudents; i++) {
            Student student = new Student(FIRST_NAMES.get(random.nextInt(FIRST_NAMES.size())),
                    LAST_NAMES.get(random.nextInt(LAST_NAMES.size())));
            studentDao.insertWithName(student);
        }
        System.out.println(formatter.formatStudents(studentDao.selectAll()));
    }

    public void generateStudentsCourses() throws SQLException, IOException {
        databaseInitializer.createStudentsCourses();
        StudentDao studentDao = new JdbcStudentDao();
        List<Integer> coursesIds = new ArrayList<>();
        for (int i = 1; i <= COURSES.size(); i++) {
            coursesIds.add(i);
        }
        for (int i = 1; i <= NUMBER_OF_STUDENTS; i++) {
            int numberOfCoursesPerStudent = random.nextInt(MAX_COURSES_PER_STUDENT) + 1;
            Collections.shuffle(coursesIds);
            List<Integer> randomCourseIds = coursesIds.subList(0, numberOfCoursesPerStudent);
            for (Integer courseId : randomCourseIds) {
                studentDao.insertCourse(i, courseId);
            }
        }
        System.out.println(formatter.formatStudents(studentDao.selectAll()));
    }

    public void giveOptions() throws IOException, SQLException {
        System.out.println("Choose an option:");
        System.out.println("a. Find all groups with less or equal students number");
        System.out.println("b. Find all students related to the course with the given name");
        System.out.println("c. Add a new student");
        System.out.println("d. Delete a student by the STUDENT_ID");
        System.out.println("e. Add a student to the course");
        System.out.println("f. Remove the student from one of their courses");
        System.out.println("g. View schedule for student");
        System.out.println("Enter only latter (lovercase): ");
        Scanner scanner = new Scanner(System.in);
        String option = scanner.next();
        if (option.equals("a")) {
            System.out.println("Enter students number: ");
            int maxNumberOfStudents = scanner.nextInt();
            GroupDao groupDao = new JdbcGroupDao();
            System.out.println(formatter.formatGroupsByNumberOfStudents(groupDao.selectByNumberOfStudents(maxNumberOfStudents)));
        } else if (option.equals("b")) {
            System.out.println("Enter course: ");
            String course = scanner.next();
            course = course.substring(0, 1).toUpperCase() + course.substring(1).toLowerCase();
            StudentDao studentDao = new JdbcStudentDao();
            System.out.println(formatter.formatStudents(studentDao.selectByCourseName(course)));
        } else if (option.equals("c")) {
            System.out.println("Write first name:");
            String firstName = scanner.next();
            System.out.println("Write last name:");
            String lastName = scanner.next();
            StudentDao studentDao = new JdbcStudentDao();
            studentDao.insertWithName(new Student(firstName, lastName));
        } else if (option.equals("d")) {
            StudentDao studentDao = new JdbcStudentDao();
            System.out.println(formatter.formatStudents(studentDao.selectAll()));
            System.out.println("Write studentId you want to delete:");
            int studentId = scanner.nextInt();
            studentDao.deleteById(studentId);
        } else if (option.equals("e")) {
            StudentDao studentDao = new JdbcStudentDao();
            System.out.println(formatter.formatStudents(studentDao.selectAll()));
            System.out.println("Write studentId:");
            int studentId = scanner.nextInt();
            System.out.println(formatter.formatCourses(studentDao.selectCoursesByStudentId(studentId)));
            JdbcCourseDao courseDao = new JdbcCourseDao();
            System.out.println(formatter.formatCourses(courseDao.selectAll()));
            System.out.println("Write courseId:");
            int courseId = scanner.nextInt();
            studentDao.insertCourse(studentId, courseId);
            System.out.println(formatter.formatCourses(studentDao.selectCoursesByStudentId(studentId)));
        } else if (option.equals("f")) {
            StudentDao studentDao = new JdbcStudentDao();
            System.out.println(formatter.formatStudents(studentDao.selectAll()));
            System.out.println("Write studentId:");
            int studentId = scanner.nextInt();
            System.out.println(formatter.formatCourses(studentDao.selectCoursesByStudentId(studentId)));
            System.out.println("Write courseId:");
            int courseId = scanner.nextInt();
            studentDao.deleteCourseByStudentIdAndCourseId(studentId, courseId);
            System.out.println(formatter.formatCourses(studentDao.selectCoursesByStudentId(studentId)));
        } else if (option.equals("g")) {
            StudentDao studentDao = new JdbcStudentDao();
            System.out.println(formatter.formatStudents(studentDao.selectAll()));
            System.out.println("Write studentId:");
            int studentId = scanner.nextInt();
            System.out.println("Write day of week:");
            String dayOfWeek = scanner.next();
            System.out.println(formatter.schedule(studentId, studentDao.selectCoursesByStudentId(studentId)));
        } else {
            System.out.println("Wrong option");
        }
        scanner.close();
    }
}
