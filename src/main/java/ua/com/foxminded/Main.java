package ua.com.foxminded;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) throws SQLException {
        Random random = new Random();

        StatementManager statementManager = new StatementManager();
        statementManager.dropExistingTables();
        statementManager.createTables();

        // TODO use DAO pattern Deanery deanery = new Deanery();

        List<String> courses = Arrays.asList("Math", "Biology", "History", "Psychology", "Computer Science", "Physics",
                "Chemistry", "English", "Geography", "Algebra");
        System.out.println(courses.toString());
        for (String course : courses) {
            statementManager.insertCourse(course);
        }

        List<String> groups = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            String group = Character.toString((char) (random.nextInt(26) + 'A'))
                    + Character.toString((char) (random.nextInt(26) + 'A')) + "-" + Integer.toString(random.nextInt(10))
                    + Integer.toString(random.nextInt(10));
            groups.add(group);
            statementManager.insertGroup(group);
        }
        System.out.println(groups.toString());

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

//        statementManager.dataFromGroups();
//        statementManager.dataFromStudents();
//        statementManager.dataFromCourses();

    }
}
