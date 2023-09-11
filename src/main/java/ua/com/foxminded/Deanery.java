package ua.com.foxminded;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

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

    static Random random = new Random();

    public Deanery() {

    }

    public void generateGroups() {
        GroupDAO groupDAO = new GroupDAOJDBC();
        groupDAO.drop();
        groupDAO.create();
        int numberOfLatters = 26;
        int numberOfDigits = 10;
        for (int i = 0; i < 10; i++) {
            Group group = new Group(Character.toString((char) (random.nextInt(numberOfLatters) + 'A'))
                    + Character.toString((char) (random.nextInt(numberOfLatters) + 'A')) + "-"
                    + Integer.toString(random.nextInt(numberOfDigits))
                    + Integer.toString(random.nextInt(numberOfDigits)));
            groupDAO.insert(group);
        }
        groupDAO.selectAll();
    }

    public void generateStudents() {
        StudentDAO studentDAO = new StudentDAOJDBC();
        studentDAO.drop();
        studentDAO.create();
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
                studentDAO.insert(student);
                remainingStudents--;
            }
        }
        for (int i = 0; i < remainingStudents; i++) {
            Student student = new Student(FIRST_NAMES.get(random.nextInt(FIRST_NAMES.size())),
                    LAST_NAMES.get(random.nextInt(LAST_NAMES.size())));
            studentDAO.insert(student);
        }
        studentDAO.selectAll();
    }

    public void generateCourses() {
        CourseDAO courseDAO = new CourseDAOJDBC();
        courseDAO.drop();
        courseDAO.create();
        for (String courseName : COURSES) {
            Course course = new Course(courseName);
            courseDAO.insert(course);
        }
        courseDAO.selectAll();
    }

    public void generateStudentsCourses() {
        StudentCourseDAO studentCourseDAO = new StudentCourseDAOJDBC();
        studentCourseDAO.drop();
        studentCourseDAO.create();
        List<Integer> coursesIds = new ArrayList<>();
        for (int i = 1; i <= COURSES.size(); i++) {
            coursesIds.add(i);
        }
        for (int i = 1; i <= NUMBER_OF_STUDENTS; i++) {
            int numberOfCoursesPerStudent = random.nextInt(MAX_COURSES_PER_STUDENT) + 1;
            Collections.shuffle(coursesIds);
            List<Integer> randomCourseIds = coursesIds.subList(0, numberOfCoursesPerStudent);
            for (Integer courseId : randomCourseIds) {
                studentCourseDAO.insert(new StudentCourse(i, courseId));
            }
        }
        studentCourseDAO.selectAll();
    }

    public void giveOptions() {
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
            GroupDAO groupDAO = new GroupDAOJDBC();
            groupDAO.selectByNumberOfStudents(maxNumberOfStudents);
        } else if (option.equals("b")) {
            System.out.println("Enter course: ");
            String course = scanner.next();
            course = course.substring(0, 1).toUpperCase() + course.substring(1).toLowerCase();
            StudentDAO studentDAO = new StudentDAOJDBC();
            studentDAO.selectByCourseName(course);
        } else if (option.equals("c")) {
            System.out.println("Write first name:");
            String firstName = scanner.next();
            System.out.println("Write last name:");
            String lastName = scanner.next();
            StudentDAO studentDAO = new StudentDAOJDBC();
            studentDAO.insert(new Student(firstName, lastName));
        } else if (option.equals("d")) {
            StudentDAO studentDAO = new StudentDAOJDBC();
            studentDAO.selectAll();
            System.out.println("Write studentId you want to delete:");
            int studentId = scanner.nextInt();
            studentDAO.deleteById(studentId);
        } else if (option.equals("e")) {
            StudentDAO studentDAO = new StudentDAOJDBC();
            studentDAO.selectAll();
            System.out.println("Write studentId:");
            int studentId = scanner.nextInt();
            StudentCourseDAO studentCourseDAO = new StudentCourseDAOJDBC();
            studentCourseDAO.selectByStudentId(studentId);
            CourseDAOJDBC courseDAOJDBC = new CourseDAOJDBC();
            courseDAOJDBC.selectAll();
            System.out.println("Write courseId:");
            int courseId = scanner.nextInt();
            studentCourseDAO.insert(new StudentCourse(studentId, courseId));
            studentCourseDAO.selectByStudentId(studentId);
        } else if (option.equals("f")) {
            StudentDAO studentDAO = new StudentDAOJDBC();
            studentDAO.selectAll();
            System.out.println("Write studentId:");
            int studentId = scanner.nextInt();
            StudentCourseDAO studentCourseDAO = new StudentCourseDAOJDBC();
            studentCourseDAO.selectByStudentId(studentId);
            System.out.println("Write courseId:");
            int courseId = scanner.nextInt();
            StudentCourse studentCourse = new StudentCourse(studentId, courseId);
            studentCourseDAO.deleteByStudentCourse(studentCourse);
            studentCourseDAO.selectByStudentId(studentId);
        } else {
            System.out.println("Wrong latter");
        }
        scanner.close();
    }
}
