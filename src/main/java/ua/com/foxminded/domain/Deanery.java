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
import ua.com.foxminded.dao.StudentDao;

public class Deanery {
    
    private static final List<String> COURSES = Arrays.asList("Math", "Biology", "History", "Psychology",
            "Computer Science", "Physics", "Chemistry", "English", "Geography", "Algebra");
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

    static Random random = new Random();

    public Deanery() {

    }

    public void generateGroups() throws SQLException, IOException {
        GroupDao groupDao = new JdbcGroupDao();
        databaseInitializer.dropGroups();
        databaseInitializer.createGroups();
        int numberOfLatters = 26;
        int numberOfDigits = 10;
        for (int i = 0; i < 10; i++) {
            Group group = new Group(Character.toString((char) (random.nextInt(numberOfLatters) + 'A'))
                    + Character.toString((char) (random.nextInt(numberOfLatters) + 'A')) + "-"
                    + Integer.toString(random.nextInt(numberOfDigits))
                    + Integer.toString(random.nextInt(numberOfDigits)));
            groupDao.insert(group);
        }
        List<Group> groups = groupDao.selectAll();
        String header = " ID |Group";
        System.out.println(header);
        System.out.println(String.join("", Collections.nCopies(header.length() - 1, "-")));
        groups.stream().forEach(group -> {
            System.out.printf("%-4s|%s %n", group.getId(), group.getName());
        });
    }

    public void generateCourses() throws SQLException, IOException {
        CourseDao courseDao = new JdbcCourseDao();
        databaseInitializer.dropCourses();
        databaseInitializer.createCourses();
        for (String courseName : COURSES) {
            Course course = new Course(courseName);
            courseDao.insert(course);
        }
        List<Course> courses = courseDao.selectAll();
        String header = " ID |     Course     |Description";
        System.out.println(header);
        System.out.println(String.join("", Collections.nCopies(header.length() - 1, "-")));
        courses.stream().forEach(course -> {
            System.out.printf("%-4s|%-16s|%s %n", course.getId(), course.getName(), course.getDescription());
        });
    }

    public void generateStudents() throws SQLException, IOException {
        StudentDao studentDao = new JdbcStudentDao();
        databaseInitializer.dropStudents();
        databaseInitializer.createStudents();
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
                studentDao.insert(student);
                remainingStudents--;
            }
        }
        for (int i = 0; i < remainingStudents; i++) {
            Student student = new Student(FIRST_NAMES.get(random.nextInt(FIRST_NAMES.size())),
                    LAST_NAMES.get(random.nextInt(LAST_NAMES.size())));
            studentDao.insert(student);
        }
        studentDao.selectAll();
    }

    public void generateStudentsCourses() {
        StudentDao studentDao = new JdbcStudentDao();
        List<Integer> coursesIds = new ArrayList<>();
        for (int i = 1; i <= COURSES.size(); i++) {
            coursesIds.add(i);
        }
        for (int i = 1; i <= NUMBER_OF_STUDENTS; i++) {
            int numberOfCoursesPerStudent = random.nextInt(MAX_COURSES_PER_STUDENT) + 1;
            Collections.shuffle(coursesIds);
            List<Integer> randomCourseIds = coursesIds.subList(0, numberOfCoursesPerStudent);
            studentDao.insertCourses(new Student(i, randomCourseIds));
        }
        studentDao.selectAll();
    }

    public void giveOptions() throws IOException, SQLException {
        System.out.println("Choose an option:");
        System.out.println("a. Find all groups with less or equal students number");
        System.out.println("b. Find all students related to the course with the given name");
        System.out.println("c. Add a new student");
        System.out.println("d. Delete a student by the STUDENT_ID");
        System.out.println("e. Add a student to the course");
        System.out.println("f. Remove the student from one of their courses");
        System.out.println("Enter only latter (lovercase): ");
        Scanner scanner = new Scanner(System.in);
        String option = scanner.next();
        if (option.equals("a")) {
            System.out.println("Enter students number: ");
            int maxNumberOfStudents = scanner.nextInt();
            GroupDao groupDao = new JdbcGroupDao();
            List<Group> groups = groupDao.selectByNumberOfStudents(maxNumberOfStudents);//TODO add output
        } else if (option.equals("b")) {
            System.out.println("Enter course: ");
            String course = scanner.next();
            course = course.substring(0, 1).toUpperCase() + course.substring(1).toLowerCase();
            StudentDao studentDao = new JdbcStudentDao();
            studentDao.selectByCourseName(course);
        } else if (option.equals("c")) {
            System.out.println("Write first name:");
            String firstName = scanner.next();
            System.out.println("Write last name:");
            String lastName = scanner.next();
            StudentDao studentDao = new JdbcStudentDao();
            studentDao.insert(new Student(firstName, lastName));
        } else if (option.equals("d")) {
            StudentDao studentDao = new JdbcStudentDao();
            studentDao.selectAll();
            System.out.println("Write studentId you want to delete:");
            int studentId = scanner.nextInt();
            studentDao.deleteById(studentId);
        } else if (option.equals("e")) {
            StudentDao studentDao = new JdbcStudentDao();
            studentDao.selectAll();
            System.out.println("Write studentId:");
            int studentId = scanner.nextInt();
            studentDao.selectCoursesByStudentId(studentId);
            JdbcCourseDao jdbcCourseDao = new JdbcCourseDao();
            List<Course> courses = jdbcCourseDao.selectAll();//TODO add output
            System.out.println("Write courseId:");
            int courseId = scanner.nextInt();
            studentDao.insertCourses(new Student(studentId, Arrays.asList(courseId)));
            studentDao.selectCoursesByStudentId(studentId);
        } else if (option.equals("f")) {
            StudentDao studentDao = new JdbcStudentDao();
            studentDao.selectAll();
            System.out.println("Write studentId:");
            int studentId = scanner.nextInt();
            studentDao.selectCoursesByStudentId(studentId);
            System.out.println("Write courseId:");
            int courseId = scanner.nextInt();
            studentDao.deleteCourseByStudentIdAndCourseId(studentId, courseId);
            studentDao.selectCoursesByStudentId(studentId);
        } else {
            System.out.println("Wrong latter");
        }
        scanner.close();
    }
}
