package ua.com.foxminded.ui;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import ua.com.foxminded.domain.Course;
import ua.com.foxminded.domain.Group;

public class SchoolFormatter {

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
    
    public String formatGroupsByNumberOfStudents(Map<Group, Integer> groupsToNumberOfStudent) {
        StringBuilder result = new StringBuilder();
        String header = "Group|Student Number";
        result.append(header + NEW_LINE);
        result.append(String.join("", Collections.nCopies(header.length() - 1, HYPHEN)) + NEW_LINE);
        for (Entry<Group, Integer> entry : groupsToNumberOfStudent.entrySet()) {
            result.append(String.format("%-8s|%s", entry.getKey().getName(), entry.getValue()) + NEW_LINE);
        }
        return result.toString();
    }
}
