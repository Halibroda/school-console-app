package ua.com.foxminded.ui;

import java.io.IOException;
import java.sql.SQLException;

import ua.com.foxminded.domain.Deanery;

public class Main {
    
    public static void main(String[] args) throws SQLException, IOException {
        Deanery deanery = new Deanery();
        deanery.generateGroups();
        deanery.generateCourses();
        //deanery.generateStudents();
        //deanery.generateStudentsCourses();
        //deanery.giveOptions();
    }
}
