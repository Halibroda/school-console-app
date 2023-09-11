package ua.com.foxminded;

public interface StudentCourseDAO {
    public void drop();
    public void create();
    public void insert(StudentCourse studentCourse);
    public void deleteById(int id);
    public void selectAll();
    public void selectByStudentId(int studentId);
    public void deleteByStudentCourse(StudentCourse studentCourse);
}
