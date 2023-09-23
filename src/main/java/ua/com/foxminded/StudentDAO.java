package ua.com.foxminded;

public interface StudentDAO {
    public void drop();
    public void create();
    public void insert(Student student);
    public void insertCourses(Student student);
    public void deleteById(int id);
    public void deleteCourseById(int id);
    public void deleteCourseByStudentIdAndCourseId(int studentId, int courseId);
    public void selectAll();
    public void selectByCourseName(String course);
    public void selectAllCourses();
    public void selectCoursesByStudentId(int studentId);
}
