package ua.com.foxminded.ui;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import ua.com.foxminded.domain.Course;
import ua.com.foxminded.domain.Group;
import ua.com.foxminded.domain.Student;

public class DataFormatter {

    private static final String WHITESPACE = " ";
    private static final String HYPHEN = "-";
    private static final String NEW_LINE = System.lineSeparator();

    public String formatCourses(List<Course> courses) {
        StringBuilder result = new StringBuilder();
        String header = " ID |     Course     |Description";
        result.append(header + NEW_LINE);
        result.append(String.join("", Collections.nCopies(header.length() - 1, "-")) + NEW_LINE);
        courses.stream().forEach(course -> {
            result.append(String.format("%-4s|%-16s|%s", course.getId(), course.getName(), course.getDescription()) + NEW_LINE);
        });
        return result.toString();
    }

    public String formatGroups(List<Group> groups) {
        StringBuilder result = new StringBuilder();
        String header = " ID |Group";
        result.append(header + NEW_LINE);
        result.append(String.join("", Collections.nCopies(header.length() - 1, "-")) + NEW_LINE);
        groups.stream().forEach(group -> {
            result.append(String.format("%-4s|%s", group.getId(), group.getName()) + NEW_LINE);
        });
        return result.toString();
    }

    public String formatGroupsByNumberOfStudents(Map<String, Integer> groupNameToNumberOfStudent) {
        StringBuilder result = new StringBuilder();
        String header = "Group|Student Number";
        result.append(header + NEW_LINE);
        result.append(String.join("", Collections.nCopies(header.length() - 1, HYPHEN)) + NEW_LINE);
        for (Entry<String, Integer> entry : groupNameToNumberOfStudent.entrySet()) {
            result.append(String.format("%-8s|%s", entry.getKey(), entry.getValue()) + NEW_LINE);
        }
        return result.toString();
    }

    public String formatStudents(List<Student> students) {
        StringBuilder result = new StringBuilder();
        String header = " ID |G ID|First Name|Last Name";
        result.append(header + NEW_LINE);
        result.append(String.join("", Collections.nCopies(header.length() - 1, HYPHEN)) + NEW_LINE);
        for (Student student : students) {
            result.append(String.format("%-4s|%-4s|%-10s|%s", student.getId(), student.getGroupId(),
                    student.getFirstName(), student.getLastName()) + NEW_LINE);
        }
        return result.toString();
    }

    public String formatStudentsCourses(Map<Student, Course> studentToCourse) {
        StringBuilder result = new StringBuilder();
        String header = " ID |SID|      Full name      |СID|Course";
        result.append(header + NEW_LINE);
        result.append(String.join("", Collections.nCopies(header.length() - 1, HYPHEN)) + NEW_LINE);
        for (Entry<Student, Course> entry : studentToCourse.entrySet()) {
            Student student = entry.getKey();
            Course course = entry.getValue();
            result.append(String.format("%-4s|%-3s|%-21s|%-3s|%s", student.getStudentCourseId(), student.getId(),
                    student.getFirstName() + WHITESPACE + student.getLastName(), course.getId(), course.getName()) + NEW_LINE);
        }
        return result.toString();
    }

    public String schedule(int studentId, List<Course> courses) {
        StringBuilder result = new StringBuilder();
        String header = " Mon |SID|   Course   |Description";
        result.append(header + NEW_LINE);
        result.append(String.join("", Collections.nCopies(header.length() - 1, HYPHEN)) + NEW_LINE);
        int time = 10;
        for (Course course : courses) {
            result.append(String.format("%s AM|%-3s|%-12s|%s",time ,studentId,
                course.getName(), course.getDescription()) + NEW_LINE);
            time++;
        }
        return result.toString();
    }
}
