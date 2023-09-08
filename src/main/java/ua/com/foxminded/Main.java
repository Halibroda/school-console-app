package ua.com.foxminded;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    
    static Random random;

    /*public static void main(String[] args) throws SQLException {
        Random random = new Random();

        StatementManager statementManager = new StatementManager();
        statementManager.dropExistingTables();
        statementManager.createTables();

        List<String> courses = Arrays.asList("Math", "Biology", "History", "Psychology", "Computer Science", "Physics",
                "Chemistry", "English", "Geography", "Algebra");
        for (String course : courses) {
            statementManager.insertCourse(course);
        }

        int numberOfLatters = 26;
        int numberOfDigits = 10;
        for (int i = 0; i < 10; i++) {
            statementManager.insertGroup(Character.toString((char) (random.nextInt(numberOfLatters) + 'A'))
                    + Character.toString((char) (random.nextInt(numberOfLatters) + 'A')) + "-" + Integer.toString(random.nextInt(numberOfDigits))
                    + Integer.toString(random.nextInt(numberOfDigits)));
        }

        List<String> firstNames = Arrays.asList("Caleb", "Grant", "Shaun", "Jamir", "Gordon", "Nicholas", "Matthias",
                "Kelton", "Grayson", "Brendan", "Fiona", "Katrina", "Jessie", "Destinee", "Maia", "Shannon", "Deja",
                "Carmen", "Carley", "Heidi");
        List<String> lastNames = Arrays.asList("Lynn", "Kaufman", "Compton", "Hunter", "Wheeler", "Rich", "Adams",
                "Ayers", "Gross", "Gillespie", "Kane", "Mcknight", "Monroe", "Lewis", "Mosley", "Anthony", "Grimes",
                "Schaefer", "Anderson", "Hodge");
        
        int numberOfGroups = 10;
        int numberOfStudents = 200;
        int minStudentsPerGroup = 10;
        int maxStudentsPerGroup = 30;
        int remainingStudents = numberOfStudents;
        int minStudentsAtLastIteration = 20;
        int minStudentsAtPrelastIteration = 40;
        for (int groupId = 1; groupId <= numberOfGroups; groupId++) {
            int groupSize = random.nextInt(maxStudentsPerGroup - minStudentsPerGroup + 1) + minStudentsPerGroup;
            if (remainingStudents < minStudentsAtLastIteration) {
                groupSize = remainingStudents;
            } else if (minStudentsAtLastIteration <= remainingStudents
                    && remainingStudents < minStudentsAtPrelastIteration) {
                groupSize = random.nextInt(remainingStudents - minStudentsAtLastIteration - 1) + minStudentsPerGroup;
            }
            for (int i = 0; i < groupSize; i++) {
                statementManager.insertStudent(groupId, firstNames.get(random.nextInt(firstNames.size())),
                        lastNames.get(random.nextInt(lastNames.size())));
                remainingStudents--;
            }
        }
        for (int i = 0; i < remainingStudents; i++) {
            statementManager.insertStudent(firstNames.get(random.nextInt(firstNames.size())),
                    lastNames.get(random.nextInt(lastNames.size())));
        }

        for (int i = 1; i <= numberOfStudents; i++) {
            int numberOfCourses = random.nextInt(3) + 1;
            List<Integer> coursesIds = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
            Collections.shuffle(coursesIds);
            List<Integer> randomCourseIds = coursesIds.subList(0, numberOfCourses);
            for (Integer courseId : randomCourseIds) {
                statementManager.insertStudentCourse(i, courseId);
            }
        }
        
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
            int studentsNumber = scanner.nextInt();
            statementManager.selectGroupsByStudentsNumber(studentsNumber);
        } else if (option.equals("b")) {
            System.out.println("Enter course: ");
            String course = scanner.next();
            course = course.substring(0, 1).toUpperCase() + course.substring(1).toLowerCase();
            statementManager.selectStudentsByCourse(course);
        } else if (option.equals("c")) {
            System.out.println("Write first name:");
            String firstName = scanner.next();
            System.out.println("Write last name:");
            String lastName = scanner.next();
            statementManager.insertStudent(firstName, lastName);
        } else if (option.equals("d")) {
            statementManager.dataFromStudents();
            System.out.println("Write studentId you want to delete:");
            int studentId = scanner.nextInt();
            statementManager.deleteStudentById(studentId);
        } else if (option.equals("e")) {
            statementManager.dataFromStudents();
            System.out.println("Write studentId:");
            int studentId = scanner.nextInt();
            statementManager.selectStudentCoursesByStudentId(studentId);
            statementManager.dataFromCourses();
            System.out.println("Write courseId:");
            int courseId = scanner.nextInt();
            statementManager.insertStudentCourse(studentId, courseId);
            statementManager.selectStudentCoursesByStudentId(studentId);
        } else if (option.equals("f")) {
            statementManager.dataFromStudents();
            System.out.println("Write studentId:");
            int studentId = scanner.nextInt();
            statementManager.selectStudentCoursesByStudentId(studentId);
            int id = scanner.nextInt();
            statementManager.deleteStudentCourseById(id);
            statementManager.selectStudentCoursesByStudentId(studentId);
        } else {
            System.out.println("Wrong latter");
        }
        
    }
    
    static String readLine() {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.next();
        scanner.close();
        return text;
    }*/
    
    public static void main(String[] args) throws SQLException {
        random = new Random();
        groups();
        students();
        courses();
    }
    
    private static void groups() {
        GroupDB groupDB = new GroupDB();
        groupDB.drop();
        groupDB.create();
        int numberOfLatters = 26;
        int numberOfDigits = 10;
        for (int i = 0; i < 10; i++) {
            Group group = new Group(Character.toString((char) (random.nextInt(numberOfLatters) + 'A'))
                    + Character.toString((char) (random.nextInt(numberOfLatters) + 'A')) + "-" + Integer.toString(random.nextInt(numberOfDigits))
                    + Integer.toString(random.nextInt(numberOfDigits)));
            groupDB.add(group);
        }
        groupDB.selectAll();
    }

    private static void courses() {
        CourseDB courseDB = new CourseDB();
        courseDB.drop();
        courseDB.create();
        List<String> courses = Arrays.asList("Math", "Biology", "History", "Psychology", "Computer Science", "Physics",
                "Chemistry", "English", "Geography", "Algebra");
        for (String courseName : courses) {
            Course course = new Course(courseName);
            courseDB.add(course);
        }
        courseDB.selectAll();
    }

    private static void students() {
        StudentDB studentDB = new StudentDB();
        studentDB.drop();
        studentDB.create();
        List<String> firstNames = Arrays.asList("Caleb", "Grant", "Shaun", "Jamir", "Gordon", "Nicholas", "Matthias",
                "Kelton", "Grayson", "Brendan", "Fiona", "Katrina", "Jessie", "Destinee", "Maia", "Shannon", "Deja",
                "Carmen", "Carley", "Heidi");
        List<String> lastNames = Arrays.asList("Lynn", "Kaufman", "Compton", "Hunter", "Wheeler", "Rich", "Adams",
                "Ayers", "Gross", "Gillespie", "Kane", "Mcknight", "Monroe", "Lewis", "Mosley", "Anthony", "Grimes",
                "Schaefer", "Anderson", "Hodge");
        
        int numberOfGroups = 10;
        int numberOfStudents = 200;
        int minStudentsPerGroup = 10;
        int maxStudentsPerGroup = 30;
        int remainingStudents = numberOfStudents;
        int minStudentsAtLastIteration = 20;
        int minStudentsAtPrelastIteration = 40;
        for (int groupId = 1; groupId <= numberOfGroups; groupId++) {
            int groupSize = random.nextInt(maxStudentsPerGroup - minStudentsPerGroup + 1) + minStudentsPerGroup;
            if (remainingStudents < minStudentsAtLastIteration) {
                groupSize = remainingStudents;
            } else if (minStudentsAtLastIteration <= remainingStudents
                    && remainingStudents < minStudentsAtPrelastIteration) {
                groupSize = random.nextInt(remainingStudents - minStudentsAtLastIteration - 1) + minStudentsPerGroup;
            }
            for (int i = 0; i < groupSize; i++) {
                Student student = new Student(firstNames.get(random.nextInt(firstNames.size())),
                        lastNames.get(random.nextInt(lastNames.size())));
                student.setGroupId(groupId);
                studentDB.add(student);
                remainingStudents--;
            }
        }
        for (int i = 0; i < remainingStudents; i++) {
            Student student = new Student(firstNames.get(random.nextInt(firstNames.size())),
                    lastNames.get(random.nextInt(lastNames.size())));
            studentDB.add(student);
        }
        studentDB.selectAll();
    }
}
