package ua.com.foxminded;

public class StudentCourse {

    int id;
    int studentId;
    int courseId;
    
    public StudentCourse(int studentId, int courseId) {
        this.studentId = studentId;
        this.courseId= courseId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }
    
    
}
