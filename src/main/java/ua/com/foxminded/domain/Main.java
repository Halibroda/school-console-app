package ua.com.foxminded.domain;

import java.io.IOException;
import java.sql.SQLException;

public class Main {
    
    public static void main(String[] args) throws SQLException, IOException {
        Deanery deanery = new Deanery();
        //deanery.generateGroups();
        deanery.generateCourses();
        //deanery.generateStudents();
        //deanery.generateStudentsCourses();
        //deanery.giveOptions();
    }
}
