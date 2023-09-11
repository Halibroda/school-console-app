package ua.com.foxminded;

public class Main {
    
    public static void main(String[] args) {
        Deanery deanery = new Deanery();
        deanery.generateGroups();
        deanery.generateStudents();
        deanery.generateCourses();
        deanery.generateStudentsCourses();
        deanery.giveOptions();
    }
}
