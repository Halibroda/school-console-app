package ua.com.foxminded.domain;

import java.util.List;

public class Student {

    private int id;
    private int groupId;
    private int studentCourseId;
    private String firstName;
    private String lastName;
    private List<Integer> courseIds;

    public Student(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public Student(int id, int groupId, String firstName, String lastName) {
        this.id = id;
        this.groupId = groupId;
        this.firstName = firstName;
        this.lastName = lastName;
    }
    
    public Student(int id, String firstName, String lastName, int studentCourseId) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.studentCourseId = studentCourseId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getGroupId() {
        return groupId;
    }

    public void setGroupId(int groupId) {
        this.groupId = groupId;
    }

    public int getStudentCourseId() {
        return studentCourseId;
    }

    public void setStudentCourseId(int studentCourseId) {
        this.studentCourseId = studentCourseId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public List<Integer> getCourseIds() {
        return courseIds;
    }

    public void setCourseIds(List<Integer> courseIds) {
        this.courseIds = courseIds;
    }
    
    public void addCourseId(int courseId) {
        this.courseIds.add(courseId);
    }
    
    public void deleteCourseById(Integer courseId) {
        this.courseIds.remove(courseId);
    }
}
